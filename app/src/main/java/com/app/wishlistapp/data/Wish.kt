package com.app.wishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wish-table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id:Long = 0L,
    @ColumnInfo("wish-title")
    val  title :String="",
    @ColumnInfo("wish-desc")
    val  description : String=""
)

object DummyWish{
    val wishList = listOf(
        Wish(
            title = "Google Watch",
            description = "Android Watch"
        ),
        Wish(
            title = "Series 10",
            description = "IOS Watch"
        )

    )
}