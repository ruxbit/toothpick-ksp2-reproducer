package com.ruxbit.somefeature

import android.util.Log
import javax.inject.Inject

class Fefe @Inject constructor(
    private val liblib: Liblib,
) {
    fun fefe() {
        Log.i("asdf", "fefe")
        liblib.liblib()
    }
}