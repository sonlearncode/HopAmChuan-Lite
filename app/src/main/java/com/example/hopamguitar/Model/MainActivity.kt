package com.example.hopamguitar.Model

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.GravityCompat
import com.example.hopamguitar.R
import com.example.hopamguitar.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        Thread.sleep(900)
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.navLeftmenu.itemIconTintList = null

        ActionBar()
        ViewPagerSetup()
    }

    //function search
    //dùng firebaseUI để làm
    @SuppressLint("ResourceType")
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.searching, menu)

        val item = menu?.findItem(R.id.searchingTool)
        val searchingView = item?.actionView as? SearchView

        searchingView?.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {
                TODO("Not yet implemented")
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                TODO("Not yet implemented")
            }
        })

        return super.onCreateOptionsMenu(menu)
    }

    private fun txtSearch(s : String?){

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        //hôm sau phải code lắng nghe sự kiện cho searching và các item ở mục navigation
        //sau đó code upload bài hát

        return super.onOptionsItemSelected(item)
    }

    private fun ViewPagerSetup() {
        val adt = viewPagerAdapter(supportFragmentManager, lifecycle)
        binding.pagerView.adapter = adt

        TabLayoutMediator(binding.tabView, binding.pagerView) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Phổ biến"
                }

                1 -> {
                    tab.text = "Khoá học"
                }

                2 -> {
                    tab.text = "Gần đây"
                }

                3 -> {
                    tab.text = "Ngẫu Nhiên"
                }
            }
        }.attach()
    }

    private fun ActionBar() {
        setSupportActionBar(binding.tlbMain)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.tlbMain.setNavigationIcon(android.R.drawable.ic_menu_sort_by_size)

        binding.tlbMain.setNavigationOnClickListener {
            binding.drMain.openDrawer(GravityCompat.START)
        }
    }


}