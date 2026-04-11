package com.max_grank.sterzvezda_application.view_models

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.max_grank.sterzvezda_application.data.models.TodoTask
import com.max_grank.sterzvezda_application.repositories.TodoRepository
import com.max_grank.sterzvezda_application.util.SearchAppBarState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class SharedViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    val searchAppBarState: MutableState<SearchAppBarState> = mutableStateOf(
        SearchAppBarState.CLOSED)
    val searchTextState: MutableState<String> = mutableStateOf("")
    private val _allTasks =
        MutableStateFlow<List<TodoTask>>(emptyList())

    val allTasks: State<Flow<List<TodoTask>>> = _allTasks as State<Flow<List<TodoTask>>> //это не по сценарию

    fun getAllTasks() {
        viewModelScope.launch {
            repository.getAllTasks.collect {
                _allTasks.value = it
            }
        }
    }
}