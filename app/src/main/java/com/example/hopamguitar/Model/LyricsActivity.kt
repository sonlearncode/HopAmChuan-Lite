package com.example.hopamguitar.Model

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.hopamguitar.databinding.ActivityLyricsBinding

class LyricsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLyricsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLyricsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setValueView()
        addActivitybtnExit()
    }

    private fun addActivitybtnExit() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setValueView() {
        binding.txtGetTitle.text = intent.getStringExtra("title")
        binding.txtGetSinger.text = intent.getStringExtra("singer")
        if (binding.txtCapo.text.toString().equals("")) {
            binding.txtCapo.visibility = View.GONE
        } else {
            binding.txtCapo.text = intent.getStringExtra("capo")
        }
        if (binding.txtTone.text.toString().equals("")) {
            binding.txtTone.visibility = View.GONE
        } else {
            binding.txtTone.text = intent.getStringExtra("tone")
        }

        binding.txtLyric.text = intent.getStringExtra("lyric")
    }
}