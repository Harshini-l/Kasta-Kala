package com.kashtakala.ui.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.kashtakala.R
import com.kashtakala.databinding.ActivityMainBinding
import com.kashtakala.ui.estimator.EstimatorFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        binding.bottomNavigation.setupWithNavController(navController)

        // If launched from DesignDetailActivity with a design id, switch to Estimator tab
        val designId = intent.getIntExtra(EstimatorFragment.ARG_DESIGN_ID, -1)
        if (designId != -1) {
            binding.bottomNavigation.selectedItemId = R.id.estimatorFragment
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        val designId = intent.getIntExtra(EstimatorFragment.ARG_DESIGN_ID, -1)
        if (designId != -1) {
            binding.bottomNavigation.selectedItemId = R.id.estimatorFragment
        }
    }
}
