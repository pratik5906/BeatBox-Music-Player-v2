package com.barryzeha.pratik.di

import androidx.fragment.app.FragmentActivity
import com.barryzeha.pratik.view.ui.adapters.ViewPagerAdapter
import com.barryzeha.pratik.view.viewmodel.MainViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


/**
 * Project KTMusicPlayer
 * Created by Barry Zea H. on 27/6/24.
 * Copyright (c)  All rights reserved.
 **/

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    @Singleton
    fun pageAdapterProvides(mainViewModel: MainViewModel, fragment:FragmentActivity,titleList:List<String>):ViewPagerAdapter =
        ViewPagerAdapter(mainViewModel,fragment,titleList)
}