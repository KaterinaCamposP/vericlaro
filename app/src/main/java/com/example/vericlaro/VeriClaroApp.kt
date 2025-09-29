package com.example.vericlaro

import android.app.Application
import com.google.firebase.FirebaseApp

class VeriClaroApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}