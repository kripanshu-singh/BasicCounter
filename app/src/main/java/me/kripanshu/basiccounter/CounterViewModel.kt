package me.kripanshu.basiccounter

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel(){
    private val _count = mutableIntStateOf(0)

    val count: MutableState<Int> = _count

    fun add(){
        _count.intValue++
    }

    fun sub(){
        _count.intValue--
    }
}