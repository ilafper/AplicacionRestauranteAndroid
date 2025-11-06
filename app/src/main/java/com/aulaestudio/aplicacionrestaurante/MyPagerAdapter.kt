package com.aulaestudio.aplicacionrestaurante


import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class MyPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> mesa1Fragment()
            1 -> mesa2Fragment()
            2 -> mesa3Fragment()
            3-> infoMenus()
            else -> mesa1Fragment()
        }
    }
}
