package com.nagarro.cleanarch.presentation.common

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentActivity

class LoadingDialog : DialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        isCancelable = false

        return FrameLayout(requireContext()).apply {
            addView(ProgressBar(requireContext()), FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.CENTER
            ))
        }
    }

    companion object {
        const val TAG = "LoadingDialog"
    }
}

fun FragmentActivity.showLoading() {
    if (isFinishing || isDestroyed) return
    if (supportFragmentManager.findFragmentByTag(LoadingDialog.TAG) != null) return

    LoadingDialog().show(supportFragmentManager, LoadingDialog.TAG)
}

fun FragmentActivity.hideLoading() {
    (supportFragmentManager.findFragmentByTag(LoadingDialog.TAG) as? DialogFragment)
        ?.dismissAllowingStateLoss()
}
