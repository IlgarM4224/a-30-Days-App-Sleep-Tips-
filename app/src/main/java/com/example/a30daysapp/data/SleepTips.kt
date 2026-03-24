package com.example.a30daysapp.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class SleepTips(
    @StringRes val adviceResourceId: Int,
    @StringRes val adviceTextResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
