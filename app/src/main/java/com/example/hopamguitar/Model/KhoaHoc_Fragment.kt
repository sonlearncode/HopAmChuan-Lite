package com.example.hopamguitar.Model

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast
import com.example.hopamguitar.Control.getlyric
import com.example.hopamguitar.Control.listSong
import com.example.hopamguitar.R
import com.example.hopamguitar.databinding.FragmentKhoaHocBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference

class KhoaHoc_Fragment : Fragment(R.layout.fragment_khoa_hoc_) {
    private lateinit var binding: FragmentKhoaHocBinding
    private lateinit var storage: FirebaseStorage
    private lateinit var storageRef: StorageReference
    private lateinit var dbref: DatabaseReference
    private lateinit var list: ArrayList<listSong>
    private lateinit var list2: ArrayList<getlyric>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentKhoaHocBinding.bind(view)

        list = arrayListOf()
        list2 = arrayListOf()

        disPlaySong()
    }


    //mai phải fix lỗi không thể hiển thị được capo và tone, sau đó tiến hành code thêm
    private fun disPlaySong() {
        storage = FirebaseStorage.getInstance()
        storageRef = storage.reference

        dbref = FirebaseDatabase.getInstance().getReference("songs")
        dbref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                list.clear()
                list2.clear()
                if (snapshot.exists()) {

                    for (item in snapshot.children) {
                        val title = item.child("title").getValue(String::class.java) ?: ""
                        val singer = item.child("singer").getValue(String::class.java) ?: ""
                        val desc = item.child("description").getValue(String::class.java) ?: ""

                        val intro = item.child("intro").getValue(String::class.java) ?: ""
                        val capo = item.child("tone").getValue(String::class.java) ?: ""
                        val lyric = item.child("lyric").getValue(String::class.java) ?: ""

                        val lv = listSong(title, singer, desc)
                        list.add(lv)

                        val lr = getlyric(title, singer, intro, capo, lyric)
                        list2.add(lr)

                    }
                }

                val check = lyricLoaded(list2)
                if(check){
                    updateListView()
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "Database error: ${error.message}")
                Toast.makeText(
                    requireActivity(),
                    "Lỗi khi tải dữ liệu từ cơ sở dữ liệu",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun updateListView() {
        val adt = listSong_adapter(requireActivity(), list, list2)
        binding.lvFr2.adapter = adt
        binding.progressBar2.visibility = View.GONE
        binding.lvFr2.visibility = View.VISIBLE
    }

    private fun lyricLoaded(ls: ArrayList<getlyric>) : Boolean{
        var flag= false
        for (item in ls) {
            val content = storageRef.child(item.lyric)

            content.getBytes(Long.MAX_VALUE).addOnSuccessListener { bytes ->
                val lrcontent = String(bytes, Charsets.UTF_8)
                item.lyric = lrcontent

            }.addOnFailureListener { exception ->
                Log.e("getFileText", "Error getting file text", exception)
            }
        }
        flag = true
        return flag
    }
}
