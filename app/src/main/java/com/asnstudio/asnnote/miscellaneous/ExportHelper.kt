package com.asnstudio.asnnote.miscellaneous

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.asnstudio.asnnote.R
import com.asnstudio.asnnote.room.BaseNote
import com.asnstudio.asnnote.util.AsnSnack
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Ekspor catatan: pengguna memilih format (TXT, JSON, HTML) terlebih dahulu, lalu aplikasi
 * membuka pemilih lokasi penyimpanan perangkat (Storage Access Framework).
 */
class ExportHelper(private val activity: AppCompatActivity) {

    private class Format(val label: String, val extension: String, val mimeType: String)

    private val formats = listOf(
        Format(activity.getString(R.string.format_txt), NoteExporter.EXTENSION_TXT, "text/plain"),
        Format(activity.getString(R.string.format_json), NoteExporter.EXTENSION_JSON, "application/json"),
        Format(activity.getString(R.string.format_html), NoteExporter.EXTENSION_HTML, "text/html")
    )

    fun export(baseNote: BaseNote) {
        MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.export)
            .setItems(formats.map { it.label }.toTypedArray()) { _, which ->
                openLocationPicker(baseNote, formats[which])
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun openLocationPicker(baseNote: BaseNote, format: Format) {
        val intent = Intent(Intent.ACTION_CREATE_DOCUMENT)
        intent.type = format.mimeType
        intent.addCategory(Intent.CATEGORY_OPENABLE)
        intent.putExtra(Intent.EXTRA_TITLE, "${NoteExporter.getFileName(baseNote)}.${format.extension}")

        pendingNote = baseNote
        pendingExtension = format.extension
        try {
            activity.startActivityForResult(intent, REQUEST_EXPORT_FILE)
        } catch (exception: Exception) {
            pendingNote = null
            AsnSnack.show(activity, R.string.something_went_wrong)
        }
    }

    fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode != REQUEST_EXPORT_FILE) {
            return
        }
        val baseNote = pendingNote
        val extension = pendingExtension
        pendingNote = null

        if (resultCode != Activity.RESULT_OK) {
            return
        }
        val uri = data?.data
        if (uri == null || baseNote == null) {
            AsnSnack.show(activity, R.string.something_went_wrong)
            return
        }
        activity.lifecycleScope.launch {
            val saved = withContext(Dispatchers.IO) {
                try {
                    val content = NoteExporter.getContent(baseNote, extension)
                    val output = activity.contentResolver.openOutputStream(uri, "wt")
                    output?.use { stream -> stream.write(content.toByteArray(Charsets.UTF_8)) }
                    output != null
                } catch (exception: Exception) {
                    false
                }
            }
            AsnSnack.show(activity, if (saved) R.string.saved_to_device else R.string.something_went_wrong)
        }
    }

    companion object {
        private const val REQUEST_EXPORT_FILE = 10

        private var pendingNote: BaseNote? = null
        private var pendingExtension = NoteExporter.EXTENSION_TXT
    }
}
