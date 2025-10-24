package com.example.hopamguitar.Model

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

class viewPagerAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle) :
    FragmentStateAdapter(fragmentManager, lifecycle) {
    override fun getItemCount(): Int {
        return 4
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> {
                PageSong_Fragment()
            }

            1 -> {
                KhoaHoc_Fragment()
            }

            2 -> {
                Previous_Fragment()
            }

            else -> {
                Random_Fragment()
            }
        }
    }
}