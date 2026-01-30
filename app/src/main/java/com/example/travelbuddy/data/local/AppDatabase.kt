package com.example.travelbuddy.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.travelbuddy.data.local.dao.CountryDao
import com.example.travelbuddy.data.local.dao.UserDao
import com.example.travelbuddy.data.local.dao.VisitedCountryDao
import com.example.travelbuddy.data.local.entity.CountryEntity
import com.example.travelbuddy.data.local.entity.UserEntity
import com.example.travelbuddy.data.local.entity.VisitedCountryEntity

/**
 * AppDatabase
 * Configuração principal da base de dados local utilizando a biblioteca Room.
 * Define as entidades (tabelas) e a versão da base de dados.
 *
 * Padrão Singleton para garantir que apenas uma instância da base de dados existe.
 */
@Database(
    entities = [
        UserEntity::class,
        CountryEntity::class,
        VisitedCountryEntity::class
    ],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {

    // DAOs para acesso aos dados
    abstract fun userDao(): UserDao
    abstract fun countryDao(): CountryDao
    abstract fun visitedCountryDao(): VisitedCountryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Retorna a instância única da base de dados (Singleton).
         * Se não existir, cria uma nova.
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "travelbuddy_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}