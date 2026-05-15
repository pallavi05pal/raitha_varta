package com.example.raitha_varta.utils

import com.example.raitha_varta.R

object DrawableResolver {
    fun resolve(resName: String): Int {
        return when (resName) {
            "crop_paddy"    -> R.drawable.crop_paddy
            "crop_areca"    -> R.drawable.crop_areca
            "crop_coconut"  -> R.drawable.crop_coconut
            "crop_tomato"   -> R.drawable.crop_tomato
            "farmer_photo"  -> R.drawable.farmer_photo
            "farmer_photo_2"-> R.drawable.farmer_photo_2
            else            -> R.drawable.crop_paddy
        }
    }
}
