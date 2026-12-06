package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.misterjerry.mysharedschedule.data.dto.ChangeStatusRequest
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.domain.repository.StatusRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MyScheduleViewModel(
    private val repository: StatusRepository
) : ViewModel() {
    private val _state = MutableStateFlow(MyScheduleState())

    //    init {
//        viewModelScope.launch {
//            repository.observeMyStatus().collect { userStatus ->
//                _state.update { currentState ->
//                    currentState.copy(
//                        status = userStatus.status,
//                        returnMessage = userStatus.statusMessage
//                    )
//                }
//            }
//        }
//    }
    init {
        viewModelScope.launch {
            val response = repository.getMyStatus(1)
            _state.update { it.copy(status = response) }
        }
    }

    val state = _state.asStateFlow()

    fun selectStatus(statusType: StatusType) {
        viewModelScope.launch {
            repository.updateStatus(ChangeStatusRequest(1, statusType))
            _state.update { it.copy(status = statusType) }
        }
    }

    fun changeStatusMessage(message: String) {
        viewModelScope.launch {
            repository.changeStatusMessage(message)
        }
    }


}