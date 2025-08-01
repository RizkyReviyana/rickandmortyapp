package com.example.rickandmortyapp // Pastikan package Anda benar

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApplication : Application() // <-- Pastikan mewarisi Application()