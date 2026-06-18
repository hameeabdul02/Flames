package com.example.data.repository

import com.example.data.database.CustomerDao
import com.example.data.database.OrderDao
import com.example.data.model.Customer
import com.example.data.model.Order
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class BiomassRepository(
    private val customerDao: CustomerDao,
    private val orderDao: OrderDao
) {
    // Customer operations
    fun getAllCustomers(): Flow<List<Customer>> = customerDao.getAllCustomers()
    fun getCustomerById(customerId: Int): Flow<Customer?> = customerDao.getCustomerById(customerId)
    fun getCustomerByEmail(email: String): Flow<Customer?> = customerDao.getCustomerByEmail(email)

    suspend fun addCustomer(customer: Customer) {
        customerDao.insertCustomer(customer)
    }

    // Order operations
    fun getAllOrders(): Flow<List<Order>> = orderDao.getAllOrders()
    fun getOrdersByCustomer(customerId: Int): Flow<List<Order>> = orderDao.getOrdersByCustomer(customerId)
    fun getOrdersByStatus(status: String): Flow<List<Order>> = orderDao.getOrdersByStatus(status)

    suspend fun placeOrder(order: Order) {
        orderDao.insertOrder(order)
    }

    suspend fun updateOrderStatus(orderId: Int, newStatus: String) {
        val order = orderDao.getAllOrders().firstOrNull()?.find { it.id == orderId }
        order?.let {
            orderDao.updateOrder(it.copy(status = newStatus))
        }
    }
}
