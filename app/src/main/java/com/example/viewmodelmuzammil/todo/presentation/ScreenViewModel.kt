package com.example.viewmodelmuzammil.todo.presentation

import androidx.lifecycle.ViewModel
import com.example.viewmodelmuzammil.domain.repository.NumberRepositroy
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class ScreenViewModel(
    private val repositroy: NumberRepositroy
) : ViewModel() {

    private val _state = MutableStateFlow(Screen1State())
    val state = _state.asStateFlow()

    fun increase(){
        _state.update {
            it.copy(
                number = _state.value.number + 1
            )
        }
    }

    fun updateName(name : String){
        _state.update {
            it.copy(
                name = name
            )
        }
    }

}