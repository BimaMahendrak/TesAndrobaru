package com.example.tesandrobaru.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter


class ViewPagerAdapter(supportFragmentManager: FragmentManager) :
    FragmentPagerAdapter(supportFragmentManager, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

        private val mfragmentlist = ArrayList<Fragment>()
        private val mfragmenttitlelist = ArrayList<String>()

    override fun getCount(): Int {
        return mfragmentlist.size
    }

    override fun getPageTitle(position: Int): CharSequence? {
        return mfragmenttitlelist[position]
    }

    override fun getItem(position: Int): Fragment {
      return mfragmentlist[position]
    }

    fun addFragment(fragment: Fragment, title: String) {
        mfragmentlist.add(fragment)
        mfragmenttitlelist.add(title)
    }

}

