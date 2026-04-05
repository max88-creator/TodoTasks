package com.max_grank.sterzvezda_application.view_models

import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max_grank.sterzvezda_application.data.models.TodoTask
import com.max_grank.sterzvezda_application.repositories.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SharedViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    private val _allTasks =
        MutableStateFlow<List<TodoTask>>(emptyList())

    val allTasks: State<Flow<List<TodoTask>>> = _allTasks as State<Flow<List<TodoTask>>>

    fun getAllTasks() {
        viewModelScope.launch {
            repository.getAllTasks.collect {
                _allTasks.value = it
            }
        }
    }
}