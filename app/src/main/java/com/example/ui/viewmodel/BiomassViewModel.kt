package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.Customer
import com.example.data.model.Order
import com.example.data.repository.BiomassRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class Screen {
    object Login : Screen()
    object CustomerDashboard : Screen()
    object AdminDashboard : Screen()
}

class BiomassViewModel(private val repository: BiomassRepository) : ViewModel() {
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Login)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _currentUser = MutableStateFlow<Customer?>(null)
    val currentUser: StateFlow<Customer?> = _currentUser.asStateFlow()

    private val _isAdmin = MutableStateFlow(false)
    val isAdmin: StateFlow<Boolean> = _isAdmin.asStateFlow()

    val customers: StateFlow<List<Customer>> = repository.getAllCustomers()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val orders: StateFlow<List<Order>> = repository.getAllOrders()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun login(email: String, password: String, isAdmin: Boolean) {
        viewModelScope.launch {
            val customer = repository.getCustomerByEmail(email).stateIn(viewModelScope, SharingStarted.Eagerly, null).value
            if (customer != null || email.isNotEmpty()) {
                _currentUser.value = customer ?: Customer(name = "User", email = email, phone = "", address = "")
                _isAdmin.value = isAdmin
                _currentScreen.value = if (isAdmin) Screen.AdminDashboard else Screen.CustomerDashboard
            }
        }
    }

    fun registerCustomer(name: String, email: String, phone: String, address: String) {
        viewModelScope.launch {
            val customer = Customer(name = name, email = email, phone = phone, address = address)
            repository.addCustomer(customer)
            _currentUser.value = customer
            _currentScreen.value = Screen.CustomerDashboard
        }
    }

    fun placeOrder(customerId: Int, biomassType: String, quantity: Double, totalPrice: Double, notes: String = "") {
        viewModelScope.launch {
            val order = Order(
                customerId = customerId,
                biomassType = biomassType,
                quantity = quantity,
                totalPrice = totalPrice,
                status = "Pending",
                notes = notes
            )
            repository.placeOrder(order)
        }
    }

    fun updateOrderStatus(orderId: Int, newStatus: String) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, newStatus)
        }
    }

    fun logout() {
        _currentUser.value = null
        _isAdmin.value = false
        _currentScreen.value = Screen.Login
    }
}

class BiomassViewModelFactory(private val repository: BiomassRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BiomassViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BiomassViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
