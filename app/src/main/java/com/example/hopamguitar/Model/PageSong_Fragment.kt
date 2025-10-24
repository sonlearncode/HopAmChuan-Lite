package com.example.hopamguitar.Model

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.hopamguitar.Control.pageSong
import com.example.hopamguitar.R
import com.example.hopamguitar.databinding.FragmentPageSongBinding

class PageSong_Fragment : Fragment(R.layout.fragment_page_song_) {
    private lateinit var binding: FragmentPageSongBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentPageSongBinding.bind(view)
        ViewRecycle()
    }

    fun ViewRecycle() {
        val list = mutableListOf<pageSong>()

        list.add(pageSong(R.drawable.topsong, "Hot trong tuần"))
        list.add(pageSong(R.drawable.hotsong, "Hot trong tháng"))
        list.add(pageSong(R.drawable.classicsong, "Nhạc bất hủ"))
        list.add(pageSong(R.drawable.newsong, "Bài hát mới"))
        list.add(pageSong(R.drawable.indiesong, "Indie Việt"))
        list.add(pageSong(R.drawable.ducasong, "Du ca"))
        list.add(pageSong(R.drawable.canonsong, "Vòng canon"))
        list.add(pageSong(R.drawable.cgafsong, "Vòng C G Am F"))
        binding.rvListpage.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        val adt = pageSong_adapter(list)
        binding.rvListpage.adapter = adt
    }

}