package com.example.hopamguitar.Model

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hopamguitar.Control.pageSong
import com.example.hopamguitar.databinding.PagesongViewrvBinding

class pageSong_adapter(private val list: List<pageSong>) :
    RecyclerView.Adapter<pageSong_adapter.viewHolder>() {
    private lateinit var binding: PagesongViewrvBinding

    inner class viewHolder(binding: PagesongViewrvBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(item: pageSong){
            binding.imgPage.setImageResource(item.image)
            binding.txtPage.text = item.note
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
        binding = PagesongViewrvBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return viewHolder(binding)
    }

    override fun onBindViewHolder(holder: viewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }
}