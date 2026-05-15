package com.example.raitha_varta.di

import android.content.Context
import com.example.raitha_varta.data.local.DailyTipDao
import com.example.raitha_varta.data.local.RaithaVartaDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): RaithaVartaDatabase {
        return RaithaVartaDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideDailyTipDao(db: RaithaVartaDatabase): DailyTipDao {
        return db.dailyTipDao()
    }
}
