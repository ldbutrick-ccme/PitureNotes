package com.piturenotes.app

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class NoteStorage(context: Context) {

    private val preferences = context.getSharedPreferences(
        "piturenotes_data",
        Context.MODE_PRIVATE
    )

    private val gson = Gson()

    fun saveNotes(notes: List<Note>) {
        preferences.edit()
            .putString("notes", gson.toJson(notes))
            .apply()
    }

    fun loadNotes(): List<Note> {
        val json = preferences.getString("notes", null)
            ?: return emptyList()

        val type = object : TypeToken<List<Note>>() {}.type

        return try {
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
