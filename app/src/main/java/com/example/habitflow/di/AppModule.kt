package com.example.habitflow.di

import android.content.Context
import androidx.room.Room
import com.example.habitflow.data.local.HabitDao
import com.example.habitflow.data.local.HabitDatabase
import com.example.habitflow.workers.WorkManagerScheduler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HabitDatabase {
        return Room.databaseBuilder(
            context,
            HabitDatabase::class.java,
            "habit_flow_db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideHabitDao(db: HabitDatabase): HabitDao {
        return db.habitDao()
    }

    @Provides
    @Singleton
    fun provideScheduler(@ApplicationContext context: Context): WorkManagerScheduler {
        return WorkManagerScheduler(context)
    }
}