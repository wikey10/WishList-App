package com.app.wishlistapp.data

import kotlinx.coroutines.flow.Flow

class WishRepository(private val  wishDAO: WishDAO) {

  suspend  fun addWish(wish: Wish){
        wishDAO.addWish(wish)
    }

    fun getWish():Flow<List<Wish>> = wishDAO.getAllWishes()

    fun wishById(id:Long) :Flow<Wish>{
        return wishDAO.getWishById(id)
    }

  suspend  fun updateWish(wish: Wish){
        wishDAO.updateWish(wish)
    }

   suspend fun deleteWish(id:Long){
        wishDAO.deleteWishById(id)
    }
}