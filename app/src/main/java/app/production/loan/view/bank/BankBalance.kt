package app.production.loan.view.bank

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.boxes.FullWidthBoxClick
import app.production.loan.components.boxes.RectangleBoxClick
import app.production.loan.components.boxes.RectangleBoxClick2
import app.production.loan.navigation.Screen
import app.production.loan.network.resource.Resource
import app.production.loan.network.viewModel.ViewModel
import app.production.loan.ui.theme.DeepBlue
import app.production.loan.ui.theme.Poppins
import org.koin.androidx.compose.koinViewModel


@Composable
fun BankBalance(navController: NavController, viewModel: ViewModel = koinViewModel()) {

    val tableState = viewModel.getTable8State.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getTableData8("bankBalance")
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 10.dp)
            .padding(top = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        // Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.back),
                    contentDescription = "back",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(24.dp)
                        .clickable(onClick = { navController.popBackStack() })
                )
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Bank Balance",
                        fontWeight = FontWeight.W600,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                }
                Spacer(modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(10.dp))
        }


        when (val state = tableState.value) {

            is Resource.Loading -> {
                item {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = DeepBlue)
                    }
                }
            }

            is Resource.Error -> {
                item {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Error: ${state.message ?: "Something went wrong"}",
                            color = Color.Red,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            is Resource.Success -> {
                val itemsList = state.data?.message ?: emptyList()
                if (itemsList.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(top = 50.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No data found",
                                color = Color.Red,
                                fontSize = 14.sp
                            )
                        }
                    }
                } else {
                    val rows = itemsList.chunked(3)

                    rows.forEach { rowItems ->
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                rowItems.forEach { item ->
                                    RectangleBoxClick2(
                                        imageUrl = item.fullImage,
                                        name = item.bankName
                                    ) {
                                        navController.navigate(Screen.BankDetails.createRoute(item.id))
                                    }
                                }
                                repeat(3 - rowItems.size) {
                                }
                            }
                        }
                        item {
                            Spacer(modifier = Modifier.height(5.dp))
                        }
                    }
                }
            }

            is Resource.Idle -> {

            }
        }
    }
}

