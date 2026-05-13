package com.hastakala.shop

import android.app.Application
import com.google.firebase.FirebaseApp
import com.hastakala.shop.data.local.AppDatabase
import com.hastakala.shop.data.repository.ShopRepository

class ShopApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { ShopRepository(database.appDao()) }

    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
