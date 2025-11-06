package com.app.zimprofessionals

import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import com.app.zimprofessionals.databinding.ActivityWelcomeBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class WelcomeActivity : BaseActivity() {

    private var _binding: ActivityWelcomeBinding? = null
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window,false)

        _binding = ActivityWelcomeBinding.inflate(layoutInflater)
        window.statusBarColor = ContextCompat.getColor(this, android.R.color.transparent)
        setContentView(binding.root)

        checkForAppUpdate()
    }

    override fun onResume() {
        super.onResume()
        resumeUpdateIfStalled()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}