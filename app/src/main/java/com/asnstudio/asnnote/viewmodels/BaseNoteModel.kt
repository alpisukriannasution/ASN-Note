package com.asnstudio.asnnote.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.viewModelScope
import com.asnstudio.asnnote.ActionMode
import com.asnstudio.asnnote.Cache
import com.asnstudio.asnnote.R
import com.asnstudio.asnnote.miscellaneous.BetterLiveData
import com.asnstudio.asnnote.room.AsnNoteDatabase
import com.asnstudio.asnnote.room.BaseNote
import com.asnstudio.asnnote.room.Folder
import com.asnstudio.asnnote.room.Header
import com.asnstudio.asnnote.room.Item
import com.asnstudio.asnnote.room.livedata.Content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BaseNoteModel(app: Application) : AndroidViewModel(app) {

    private val baseNoteDao = AsnNoteDatabase.getDatabase(app).getBaseNoteDao()

    private val pinned = Header(app.getString(R.string.pinned))
    private val others = Header(app.getString(R.string.others))

    val baseNotes = Content(baseNoteDao.getFrom(Folder.NOTES), ::transform)

    val searchQuery = BetterLiveData(String())
    val searchResults = Transformations.switchMap(searchQuery) { keyword ->
        if (keyword.isEmpty()) {
            MutableLiveData(emptyList())
        } else {
            Transformations.map(baseNoteDao.getBaseNotesByKeyword(keyword, Folder.NOTES), ::transform)
        }
    }

    val actionMode = ActionMode()

    init {
        baseNoteDao.getAll().observeForever { list -> Cache.list = list }
        executeAsync { baseNoteDao.moveAll(Folder.ARCHIVED, Folder.NOTES) }
    }

    fun updateSearchKeyword(keyword: String) {
        if (searchQuery.value != keyword) {
            searchQuery.value = keyword
        }
    }

    fun pinBaseNote(pinned: Boolean) {
        val ids = actionMode.selectedIds.toLongArray()
        actionMode.close(false)
        executeAsync { baseNoteDao.updatePinned(ids, pinned) }
    }

    fun deleteBaseNotes() {
        val ids = actionMode.selectedIds.toLongArray()
        actionMode.close(false)
        executeAsync { baseNoteDao.delete(ids) }
    }

    private fun transform(list: List<BaseNote>): List<Item> {
        if (list.isEmpty() || !list[0].pinned) {
            return list
        }
        val firstUnpinnedNote = list.indexOfFirst { baseNote -> !baseNote.pinned }
        val items = ArrayList<Item>(list.size + 2)
        items.add(pinned)
        list.forEachIndexed { index, baseNote ->
            if (index == firstUnpinnedNote) {
                items.add(others)
            }
            items.add(baseNote)
        }
        return items
    }

    private fun executeAsync(function: suspend () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) { function() }
    }
}
