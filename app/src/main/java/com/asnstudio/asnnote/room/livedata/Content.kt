package com.asnstudio.asnnote.room.livedata

import androidx.lifecycle.LiveData
import com.asnstudio.asnnote.room.BaseNote
import com.asnstudio.asnnote.room.Item

class Content(liveData: LiveData<List<BaseNote>>, transform: (List<BaseNote>) -> List<Item>) : LiveData<List<Item>>() {

    init {
        liveData.observeForever { list -> value = transform(list) }
    }
}
