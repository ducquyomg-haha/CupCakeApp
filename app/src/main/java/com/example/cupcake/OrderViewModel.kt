package com.example.cupcake

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class OrderUiState(
     val quantity: Int=0,
    val flavor:String="",
    val date:String="",
    val price: String="$0.00"
)

class OrderViewModel : ViewModel() {
    private val _uiState= MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setQuantity(numberCupcakes: Int){
        _uiState.update{currentState->
            currentState.copy(
                quantity = numberCupcakes,
                price =  "$${numberCupcakes * 2}.00"
            )
        }
    }

    fun setFlavor(desiredFlavor: String){
        _uiState.update{it.copy(flavor = desiredFlavor)}
    }

    fun setDate(pickupDate: String){
        _uiState.update{it.copy(date=pickupDate)}
    }

    fun resetOrder(){
        _uiState.value = OrderUiState()
    }
}