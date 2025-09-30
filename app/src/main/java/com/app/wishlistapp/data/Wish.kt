package com.app.wishlistapp.data

data class Wish(
    val id:Long = 0L,
    val  title :String="",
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