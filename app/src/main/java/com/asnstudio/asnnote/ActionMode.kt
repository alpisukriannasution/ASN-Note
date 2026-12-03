package com.asnstudio.asnnote

import androidx.lifecycle.MutableLiveData
import com.asnstudio.asnnote.miscellaneous.BetterLiveData
import com.asnstudio.asnnote.miscellaneous.Event
import com.asnstudio.asnnote.room.BaseNote

class ActionMode {

    val enabled = BetterLiveData(false)
    val count = BetterLiveData(0)
    val selectedNotes = HashMap<Long, BaseNote>()
    val selectedIds = selectedNotes.keys
    val closeListener = MutableLiveData<Event<Set<Long>>>()

    private fun refresh() {
        count.value = selectedNotes.size
        enabled.value = selectedNotes.isNotEmpty()
    }

    fun add(id: Long, baseNote: BaseNote) {
        selectedNotes[id] = baseNote
        refresh()
    }

    fun remove(id: Long) {
        selectedNotes.remove(id)
        refresh()
    }

    fun close(notify: Boolean) {
        val previous = HashSet(selectedIds)
        selectedNotes.clear()
        refresh()
        if (notify) {
            closeListener.value = Event(previous)
        }
    }

    fun isEnabled() = enabled.value

    fun getFirstNote() = selectedNotes.values.first()
}
