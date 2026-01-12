package com.barryzeha.pratik

import android.annotation.SuppressLint
import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.content.SharedPreferences
import android.os.Build
import android.os.IBinder
import androidx.appcompat.app.AppCompatDelegate
import com.barryzeha.core.common.MyPreferences
import com.barryzeha.core.common.SettingsKeys
import com.barryzeha.core.common.getThemeResValue
import com.barryzeha.core.common.startOrUpdateService
import com.barryzeha.pratik.common.createNotificationChannel
import com.barryzeha.pratik.service.MusicPlayerService

import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class MyApp:Application() ,ServiceConnection{
    @Inject
    lateinit var defaultPrefs:SharedPreferences
    companion object{
        @SuppressLint("StaticFieldLeak")
        private var _context: Context?=null
        val context  get() = _context!!

        val mPrefs:MyPreferences by lazy { MyPreferences(context) }
    }
    override fun onCreate() {
        if(_context==null){
            _context = this
        }
        super.onCreate()
        setUpGlobalPreferences()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createNotificationChannel(this)
        }
        // Start service
        startOrUpdateService(this, MusicPlayerService::class.java,this)
    }

    override fun onServiceConnected(name: ComponentName?, service: IBinder?) {}
    override fun onServiceDisconnected(name: ComponentName?) {}
    private fun setUpGlobalPreferences(){
        setTheme(getThemeResValue())
        if(Build.VERSION.SDK_INT<Build.VERSION_CODES.S){
            if(defaultPrefs.getBoolean(SettingsKeys.DEFAULT_THEME.name,false)){
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            }else{
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}