package com.example.fragmentsandnavigation

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment(R.layout.fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        findNavController().navigate(R.id.settingsFragment)

//        val action = HomeFragmentDirections.actionHomeFragmentToSettingsFragment()
//        findNavController().navigate(action)

        val action = HomeFragmentDirections.actionHomeFragmentToDetailsFragment("username")
        findNavController().navigate(action)
    }
}