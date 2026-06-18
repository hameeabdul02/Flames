package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Customer
import com.example.data.model.Order
import com.example.ui.theme.BioGreen
import com.example.ui.theme.EarthBg
import com.example.ui.theme.AccentAmber
import com.example.ui.viewmodel.BiomassViewModel

@Composable
fun AdminDashboard(
    viewModel: BiomassViewModel,
    modifier: Modifier = Modifier
) {
    val orders by viewModel.orders.collectAsState()
    val customers by viewModel.customers.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(EarthBg)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Admin Dashboard", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = { viewModel.logout() }) {
                Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
            }
        }

        // Stats
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .background(androidx.compose.ui.graphics.Color.White),
                colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("${orders.size}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = BioGreen)
                    Text("Orders", fontSize = 12.sp)
                }
            }
            Card(
                modifier = Modifier
                    .weight(1f)
                    .background(androidx.compose.ui.graphics.Color.White),
                colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("${customers.size}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = BioGreen)
                    Text("Customers", fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Orders List
        Text("Pending Orders", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(orders.filter { it.status == "Pending" }) { order ->
                AdminOrderCard(order)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun AdminOrderCard(order: Order) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Order #${order.id}", fontWeight = FontWeight.Bold)
                    Text(order.biomassType, fontSize = 14.sp)
                }
                Text("₹${order.totalPrice}", fontWeight = FontWeight.Bold, color = BioGreen)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = BioGreen)
                ) {
                    Text("Approve", fontSize = 12.sp)
                }
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = AccentAmber)
                ) {
                    Text("Reject", fontSize = 12.sp)
                }
            }
        }
    }
}
