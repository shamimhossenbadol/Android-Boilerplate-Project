package com.example.structure.utils

import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

object AppUtils {

    fun rateThisApp(context: Context) {
        val appLink = "https://play.google.com/store/apps/details?id=${context.packageName}"
        val intent = Intent(Intent.ACTION_VIEW, appLink.toUri()).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun shareApp(context: Context) {
        val appName = "Islamic E-book Collections"
        val shareableLink = "https://play.google.com/store/apps/details?id=${context.packageName}"
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, appName)
            putExtra(
                Intent.EXTRA_TEXT,
                "Check out this awesome app to read popular islamic pdf: $shareableLink"
            )
        }
        context.startActivity(Intent.createChooser(shareIntent, "Share via"))
    }

    fun openFacebook(context: Context) {
        val appLink = "https://facebook.com/codespherestudio"
        val intent = Intent(Intent.ACTION_VIEW, appLink.toUri()).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun openWhatsApp(context: Context) {
        val appLink = "https://wa.me/+8801630133873"
        val intent = Intent(Intent.ACTION_VIEW, appLink.toUri()).apply {
            addCategory(Intent.CATEGORY_BROWSABLE)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
