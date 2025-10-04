package com.app.wishlistapp

import android.content.Context
import androidx.room.Room
import com.app.wishlistapp.data.WishDatabase
import com.app.wishlistapp.data.WishRepository

object Graph {

    lateinit var database: WishDatabase


    val wishRepository by lazy {
        WishRepository(wishDAO = database.wishDao())
    }

    fun provider(context: Context){
        database = Room.databaseBuilder(
            context = context,
            WishDatabase::class.java,"wishlist.db"
        ).build()
    }

}