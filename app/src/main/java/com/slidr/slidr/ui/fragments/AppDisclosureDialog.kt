package com.slidr.slidr.ui.fragments


import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.slidr.slidr.R


class AppDisclosureDialog : DialogFragment() {
    private var yesListener: (() -> Unit)? = null

    fun setYesListener(listener: () -> Unit){
        yesListener = listener
    }


    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return MaterialAlertDialogBuilder(requireContext(), R.style.AlertDialogTheme)
            .setTitle("App Disclosure")
            .setMessage(
                "RUN collects location data using Google Maps to enable access to " +
                        "current location updates even when the app is closed or not in use. " +
                        "This is required for accurate calculation of your total distance covered."
            )
            .setIcon(R.drawable.ic_run)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
    }

}