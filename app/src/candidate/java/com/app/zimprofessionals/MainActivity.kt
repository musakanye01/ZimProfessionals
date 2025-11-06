package com.app.zimprofessionals

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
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
        } else {
            checkForAppUpdate()
        }

        window.statusBarColor = ContextCompat.getColor(this, android.R.color.transparent)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        configureInsets()
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navHost = supportFragmentManager.findFragmentById(R.id.navHost) as NavHostFragment

        navController = navHost.navController
        appBarConfiguration = AppBarConfiguration(setOf(R.id.dashboard, R.id.job, R.id.profile))

        binding.bottomNav.setupWithNavController(navController)

        setupActionBarWithNavController(navController, appBarConfiguration)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            if (destination.id == R.id.jobDetailFragment
                || destination.id == R.id.editProfileFragment
                || destination.id == R.id.applyFragment
                || destination.id == R.id.deleteAccountFragment
                || destination.id == R.id.deleteAccountResultFragment
            ) {
                supportActionBar?.show()
                if (binding.bottomNav.isVisible) {
                    binding.bottomNav.visibility = View.GONE
                }
            } else {
                supportActionBar?.hide()
                binding.bottomNav.visibility = View.VISIBLE
            }
        }
    }

    override fun onResume() {
        super.onResume()
        resumeUpdateIfStalled()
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

    private fun configureInsets() {
        WindowCompat.setDecorFitsSystemWindows(window, false)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())

            val layoutParams = (view.layoutParams as ViewGroup.MarginLayoutParams).apply {
                leftMargin = insets.left
                rightMargin = insets.right
                bottomMargin = insets.bottom
                topMargin = insets.top
            }
            view.layoutParams = layoutParams
            WindowInsetsCompat.CONSUMED
        }
    }
}

// TODO: For now let's just logout the user but in later versions, trying to login in
//  The background is ideal.When authentication fails then, we logout the user
