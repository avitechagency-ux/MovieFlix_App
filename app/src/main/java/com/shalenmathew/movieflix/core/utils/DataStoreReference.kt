package com.shalenmathew.movieflix.core.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

const val USER_DATASTORE= "user_datastore"

private val Context.userDatastore:DataStore<Preferences> by preferencesDataStore(USER_DATASTORE) // createDataStore is a property we created and
// in simple words making Context to extend it in this way we made createDataStore a property of Context

val IS_INTRO_COMPLETED = booleanPreferencesKey("IS_INTRO_COMPLETED")
val LAST_SELECTED_LIBRARY_TAB = intPreferencesKey("LAST_SELECTED_LIBRARY_TAB")
val SELECTED_LANGUAGE = stringPreferencesKey("SELECTED_LANGUAGE")
val ACCOUNT_NAME = stringPreferencesKey("ACCOUNT_NAME")
val ACCOUNT_EMAIL = stringPreferencesKey("ACCOUNT_EMAIL")
val ACCOUNT_FAVORITE_GENRE = stringPreferencesKey("ACCOUNT_FAVORITE_GENRE")
val ACCOUNT_REGION = stringPreferencesKey("ACCOUNT_REGION")

object DataStoreReference{

    suspend fun updateIntroCompleted(context:Context, value:Boolean=false){
        context.userDatastore.edit {
            it[IS_INTRO_COMPLETED] = value
        }
        // its a asynchronous so we need to add in suspend
    }

  fun isIntroCompleted(context: Context)=context.userDatastore.data.map {
        it[IS_INTRO_COMPLETED]?:false
      // datastore returns flow
    }

    suspend fun setLastSelectedLibraryTab(context: Context, value: Int) {
        context.userDatastore.edit {
            it[LAST_SELECTED_LIBRARY_TAB] = value
        }
    }

    fun getLastSelectedLibraryTab(context: Context) = context.userDatastore.data.map {
        it[LAST_SELECTED_LIBRARY_TAB] ?: 0
    }

    suspend fun setSelectedLanguage(context: Context, value: String) {
        context.userDatastore.edit {
            it[SELECTED_LANGUAGE] = value
        }
    }

    fun getSelectedLanguage(context: Context) = context.userDatastore.data.map {
        it[SELECTED_LANGUAGE] ?: "en-US"
    }

    fun getAccountName(context: Context) = context.userDatastore.data.map {
        it[ACCOUNT_NAME] ?: ""
    }

    fun getAccountEmail(context: Context) = context.userDatastore.data.map {
        it[ACCOUNT_EMAIL] ?: ""
    }

    fun getAccountFavoriteGenre(context: Context) = context.userDatastore.data.map {
        it[ACCOUNT_FAVORITE_GENRE] ?: ""
    }

    fun getAccountRegion(context: Context) = context.userDatastore.data.map {
        it[ACCOUNT_REGION] ?: "United States (US)"
    }

    suspend fun saveAccountProfile(
        context: Context,
        name: String,
        email: String,
        favoriteGenre: String
    ) {
        context.userDatastore.edit {
            it[ACCOUNT_NAME] = name.trim()
            it[ACCOUNT_EMAIL] = email.trim()
            it[ACCOUNT_FAVORITE_GENRE] = favoriteGenre.trim()
        }
    }

    suspend fun setAccountRegion(context: Context, region: String) {
        context.userDatastore.edit {
            it[ACCOUNT_REGION] = region
        }
    }

    suspend fun resetAccountProfile(context: Context) {
        context.userDatastore.edit {
            it.remove(ACCOUNT_NAME)
            it.remove(ACCOUNT_EMAIL)
            it.remove(ACCOUNT_FAVORITE_GENRE)
        }
    }
}