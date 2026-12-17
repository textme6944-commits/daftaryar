package com.daftaryar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Debt(
    val title: String,
    val amount: Long,
    val type: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                DaftarYarApp()
            }
        }
    }
}

@Composable
fun DaftarYarApp() {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("بدهی") }
    val debts = remember { mutableStateListOf<Debt>() }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("دفتر یار") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("عنوان قرض یا طلب") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("مبلغ به تومان") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Row {
                Button(onClick = { type = "بدهی" }) {
                    Text("بدهی")
                }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { type = "طلب" }) {
                    Text("طلب")
                }
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    val value = amount.toLongOrNull()
                    if (title.isNotBlank() && value != null && value > 0) {
                        debts.add(Debt(title, value, type))
                        title = ""
                        amount = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ثبت")
            }

            Spacer(Modifier.height(16.dp))

            Text("فهرست پرداخت‌ها و بدهی‌ها")

            LazyColumn {
                items(debts) { debt ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(debt.title)
                            Text("${debt.type} - ${debt.amount} تومان")
                        }
                    }
                }
            }
        }
    }
}
