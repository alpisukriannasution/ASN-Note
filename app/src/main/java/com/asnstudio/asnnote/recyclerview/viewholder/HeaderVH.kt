package com.asnstudio.asnnote.recyclerview.viewholder

import androidx.recyclerview.widget.RecyclerView
import com.asnstudio.asnnote.databinding.RecyclerHeaderBinding
import com.asnstudio.asnnote.room.Header

class HeaderVH(private val binding: RecyclerHeaderBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(header: Header) {
        binding.root.text = header.label
    }
}
