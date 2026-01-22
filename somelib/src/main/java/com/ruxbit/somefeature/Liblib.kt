package com.ruxbit.somefeature

import android.util.Log
import javax.inject.Inject

class Liblib @Inject constructor(
    private val liblib2: Liblib2,
) {
    fun liblib() {
        Log.i("asdf", "liblib")
        liblib2.liblib2()
    }
}

class Liblib2 @Inject constructor() {
    fun liblib2() {
        Log.i("asdf", "liblib2")
    }
}

class Member {
    @Inject
    lateinit var liblib2: Liblib2

    fun member() {
        Log.i("asdf", "member")
    }
}