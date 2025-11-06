package com.app.zimprofessionals

import android.graphics.drawable.AnimatedVectorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.snackbar.Snackbar

abstract class BaseFragment<V : ViewBinding> : Fragment() {
    private var _binding: V? = null
    protected val binding: V get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = bindFragment(inflater, container, false)
        return binding.root
    }

    abstract fun bindFragment(
        inflater: LayoutInflater,
        container: ViewGroup?,
        attachToRoot: Boolean
    ): V

    fun showSnackBar(message: String) {
        val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottomNav)
        if (bottomNav != null) {
            val snackBar = Snackbar.make(bottomNav, message, Snackbar.LENGTH_LONG)
                .setAnchorView(bottomNav)

            val snackView = snackBar.view
            val snackTextView =
                snackView.findViewById<TextView>(com.google.android.material.R.id.snackbar_text)
            snackTextView.maxLines = 10
            snackBar.show()

        } else {
            val snackBar = Snackbar.make(requireView(), message, Snackbar.LENGTH_LONG)

            val snackView = snackBar.view
            val snackTextView =
                snackView.findViewById<TextView>(com.google.android.material.R.id.snackbar_text)
            snackTextView.maxLines = 10
            snackBar.show()
        }
    }

    protected fun getLoadingIndicator(imageView: ShapeableImageView): AnimatedVectorDrawable {
        imageView.setImageResource(R.drawable.loading_indicator)
        val avd = imageView.drawable as AnimatedVectorDrawable
        return avd.apply {
            start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}

// TODO: show snackBar on top of fab not bottom app bar
