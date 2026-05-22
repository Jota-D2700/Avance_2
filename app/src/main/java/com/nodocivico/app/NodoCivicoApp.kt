package com.nodocivico.app

import android.app.Application
import com.nodocivico.app.data.AppDatabase

class NodoCivicoApp : Application() {
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }
}