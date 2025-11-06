package com.app.zimprofessionals.auth

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.ViewGroup.MarginLayoutParams
import androidx.annotation.RequiresApi
import androidx.annotation.VisibleForTesting
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.app.zimprofessionals.BaseActivity
import com.app.zimprofessionals.MainActivity
import com.app.zimprofessionals.R
import com.app.zimprofessionals.databinding.ActivityLoginBinding
import com.app.zimprofessionals.model.AuthResponse
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : BaseActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var navController: NavController

    private var _binding: ActivityLoginBinding? = null
    private val binding: ActivityLoginBinding
        get() = _binding!!

    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    var authResult: AuthResponse? = null

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityLoginBinding.inflate(layoutInflater)

        configureInsets()
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        val navHost =
            supportFragmentManager.findFragmentById(R.id.login_nav_host) as NavHostFragment
        navController = navHost.navController
        appBarConfiguration = AppBarConfiguration(navController.graph)

        setupActionBarWithNavController(navController, appBarConfiguration)

        supportFragmentManager.setFragmentResultListener(USER_RESPONSE, this)
        { _, bundle ->
            authResult = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                bundle.getParcelable(USER_RESPONSE, AuthResponse::class.java)
            } else {
                bundle.getParcelable(USER_RESPONSE)
            }
            loginUser(bundle)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    fun showLoadingIndicator(isLoading: Boolean) {
        binding.loginProgressIndicator.visibility = if (isLoading) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    @RequiresApi(Build.VERSION_CODES.M)
    private fun configureInsets() {
        WindowCompat.setDecorFitsSystemWindows(window, false)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())

            val layoutParams = (view.layoutParams as MarginLayoutParams).apply {
                leftMargin = insets.left
                rightMargin = insets.right
                bottomMargin = insets.bottom
                topMargin = insets.top
            }
            view.layoutParams = layoutParams
            WindowInsetsCompat.CONSUMED
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun loginUser(bundle: Bundle) {
        val userResponse = bundle.getParcelable<AuthResponse>(USER_RESPONSE)
        if (userResponse != null) {
            auth.login(userResponse)

            val intent = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            startActivity(intent)
        }
    }
}

// TODO: Show help text as password type