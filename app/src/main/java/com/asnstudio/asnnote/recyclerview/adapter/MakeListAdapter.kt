package com.asnstudio.asnnote.recyclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.asnstudio.asnnote.databinding.RecyclerListItemBinding
import com.asnstudio.asnnote.recyclerview.DragCallback
import com.asnstudio.asnnote.recyclerview.ListItemListener
import com.asnstudio.asnnote.recyclerview.viewholder.MakeListVH
import com.asnstudio.asnnote.room.ListItem

class MakeListAdapter(
    elevation: Float,
    val list: ArrayList<ListItem>,
    private val listener: ListItemListener
) : RecyclerView.Adapter<MakeListVH>() {

    private val touchHelper = ItemTouchHelper(DragCallback(elevation, this))

    override fun onAttachedToRecyclerView(recyclerView: RecyclerView) {
        touchHelper.attachToRecyclerView(recyclerView)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: MakeListVH, position: Int) {
        holder.bind(list[position])
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MakeListVH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = RecyclerListItemBinding.inflate(inflater, parent, false)
        binding.root.background = parent.background
        return MakeListVH(binding, listener, touchHelper)
    }
}
