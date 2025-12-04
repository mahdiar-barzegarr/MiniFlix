package ir.company.tvapp.data.local

import androidx.annotation.DrawableRes

data class Movie(
    val id: Int,
    val title: String,
    @DrawableRes val imageUrl: Int,
    val videoUrl: String,

    )
