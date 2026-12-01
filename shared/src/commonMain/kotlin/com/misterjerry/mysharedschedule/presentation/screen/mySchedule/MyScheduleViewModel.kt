package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.repository.StatusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MyScheduleViewModel(
    private val repository: StatusRepository
) : ViewModel() {
    init {
        viewModelScope.launch {
            repository.observeMyStatus().collect{userStatus ->
                _state.update { currentState->
                    currentState.copy(status = userStatus.status)
                }
            }
        }
    }

    private val _state = MutableStateFlow(MyScheduleState())
    val state = _state.asStateFlow()


    fun selectStatus(statusType: StatusType) {
        viewModelScope.launch {
            repository.updateStatus(statusType)
        }
    }


}