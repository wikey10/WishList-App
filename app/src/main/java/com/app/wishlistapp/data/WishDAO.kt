package com.app.wishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDAO{

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun addWish(wishEntity: Wish)

    //Loads all the wishes from table
    @Query("Select * from `wish-table`")
    abstract fun getAllWishes() : Flow<List<Wish>>

    @Update
    abstract suspend fun updateWish(wishEntity: Wish)

    @Delete
    abstract suspend fun deleteWish(wishEntity: Wish): Int

    // Option 2: Delete using id
    @Query("DELETE FROM `wish-table` WHERE id = :id")
    abstract suspend fun deleteWishById(id: Long): Int

    @Query("SELECT * FROM `wish-table` WHERE id = :id")
    abstract fun getWishById(id: Long):Flow<Wish>

}