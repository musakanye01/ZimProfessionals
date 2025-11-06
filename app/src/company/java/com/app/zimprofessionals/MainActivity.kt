package com.app.zimprofessionals

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.annotation.RequiresApi
import androidx.core.view.isVisible
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.app.zimprofessionals.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var navController: NavController

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (!auth.isLoggedIn()) {
            val intent = Intent(this, WelcomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
            return
        }

        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.bottomAppBar)

        val navHost = supportFragmentManager.findFragmentById(R.id.navHost) as NavHostFragment
        navController = navHost.navController
        appBarConfiguration =
            AppBarConfiguration(setOf(R.id.home, R.id.profile, R.id.job), binding.drawerLayout)

        binding.navView.setupWithNavController(navController)
        setupActionBarWithNavController(navController, appBarConfiguration)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            if (destination.id == R.id.applicant
                || destination.id == R.id.createJobFragment
                || destination.id == R.id.coverLetterFragment
                || destination.id == R.id.editProfileFragment
            ) {
                if (binding.bottomAppBar.isVisible) {
                    binding.fabAddNewJob.isEnabled = false
                    binding.bottomAppBar.visibility = View.GONE
                }
            } else {
                binding.bottomAppBar.visibility = View.VISIBLE
                binding.fabAddNewJob.isEnabled = true
            }
        }

        binding.fabAddNewJob.setOnClickListener {
            navController.navigate(R.id.createJobFragment)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    fun showLoadingIndicator(isLoading: Boolean) {
        binding.loadingIndicator.visibility = if (isLoading) {
            binding.navHost.isVisible = false
            View.VISIBLE
        } else {
            binding.navHost.isVisible = true
            View.GONE
        }
    }
}
// TODO: For now let's just logout the user but in later versions, trying to login in
//  the background is ideal.When authentication fails then, we logout the user

