package com.luka.wealthtracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager = findViewById<ViewPager2>(R.id.lb_li_view_pager)
        val tabLayout = findViewById<TabLayout>(R.id.lb_li_tab_layout)

        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL

        viewPager.adapter = WealthPagerAdapter(this)

        val tabTitles = listOf("Input", "Analytics", "Profile")
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }
}
