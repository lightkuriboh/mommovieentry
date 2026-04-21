package com.example.mommovie

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val hubUrl = "https://lightkuriboh.github.io/mommovie/"

        val intent = Intent(Intent.ACTION_VIEW, hubUrl.toUri())
        intent.addCategory(Intent.CATEGORY_BROWSABLE)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        val targetPackage = "com.tcl.browser"

        try {
            packageManager.getPackageInfo(targetPackage, 0)
            intent.setPackage(targetPackage)
        } catch (e: Exception) {
            intent.setPackage(null)
        }

        try {
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            Toast.makeText(this, "No browser found on this device!", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}