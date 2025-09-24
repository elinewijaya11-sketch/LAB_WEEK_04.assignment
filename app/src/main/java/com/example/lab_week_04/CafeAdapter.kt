package com.example.lab_week_04

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

// Title & description dari strings.xml
val TABS_FIXED = listOf(
    R.string.starbucks_title to R.string.starbucks_desc,
    R.string.janjijiwa_title to R.string.janjijiwa_desc,
    R.string.kopikenangan_title to R.string.kopikenangan_desc,
)

class CafeAdapter(
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle
) : FragmentStateAdapter(fragmentManager, lifecycle) {

    override fun getItemCount(): Int = TABS_FIXED.size

    override fun createFragment(position: Int): Fragment {
        val (titleRes, descRes) = TABS_FIXED[position]
        val content = "${fragmentManager.context.getString(titleRes)}\n\n${fragmentManager.context.getString(descRes)}"
        return CafeDetailFragment.newInstance(content)
    }
}
