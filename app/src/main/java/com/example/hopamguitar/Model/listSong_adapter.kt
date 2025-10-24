package com.example.hopamguitar.Model

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import com.example.hopamguitar.Control.getlyric
import com.example.hopamguitar.Control.listSong
import com.example.hopamguitar.R

class listSong_adapter(val activity: Activity, val list: List<listSong>, val list2: List<getlyric>) :
    ArrayAdapter<listSong>(activity, R.layout.listsong_item) {


    override fun getCount(): Int {
        return list.size
    }

    @SuppressLint("MissingInflatedId", "ViewHolder")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val contexts = activity.layoutInflater
        val rowView = contexts.inflate(R.layout.listsong_item, parent, false)

        val name_song = rowView.findViewById<TextView>(R.id.txt_nameSong)
        val singer = rowView.findViewById<TextView>(R.id.txt_singer)
        val demo = rowView.findViewById<TextView>(R.id.txt_demo)

        name_song.text = list[position].title
        singer.text = list[position].singer
        demo.text = list[position].description

        rowView.setOnClickListener {
            val i = Intent(activity, LyricsActivity::class.java)
            i.putExtra("title", list[position].title)
            i.putExtra("singer", list[position].singer)
            i.putExtra("capo", list2[position].capo)
            i.putExtra("tone", list2[position].tone)
            i.putExtra("lyric", list2[position].lyric)
            activity.startActivity(i)
        }
        return rowView
    }
}