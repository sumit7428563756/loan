package app.production.loan.view.creditScore

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.base64.Base64Image
import app.production.loan.components.base64.Base64ImageDecoder
import app.production.loan.components.boxes.FullWidthBox3
import app.production.loan.components.boxes.FullWidthBoxClick
import app.production.loan.components.boxes.ImgFullWidthBoxClick2
import app.production.loan.components.boxes.ImgFullWidthBoxClick3
import app.production.loan.components.texts.HtmlText
import app.production.loan.navigation.Screen
import app.production.loan.network.resource.Resource
import app.production.loan.network.viewModel.ViewModel
import app.production.loan.ui.theme.DeepBlue
import app.production.loan.ui.theme.Poppins
import org.koin.androidx.compose.koinViewModel

@Composable
fun CardValidator(
    navController: NavController,
    viewModel: ViewModel = koinViewModel()
) {

    val tableState = viewModel.getTable6State.collectAsState()
    var expandedItemId by remember { mutableStateOf<String?>(null) }


    LaunchedEffect(Unit) {
        viewModel.getTableData6("creditCardValidator")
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
                        text = "Credit Card Validator",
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
                    items(itemsList, key = { it.id }) { item ->
                        Column {
                            ImgFullWidthBoxClick3(
                                icon = item.image ?: "",
                                name = item.title
                            ) {
                                expandedItemId = if (expandedItemId == item.id) null else item.id
                            }

                            if (expandedItemId == item.id) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) {
                                        val raw = item.data

                                        when {
                                            Base64ImageDecoder.isBase64Image(raw) -> {
                                                Base64Image(raw)
                                            }

                                            else -> {
                                                HtmlText(html = raw)
                                            }
                                    }
                                }
                            }
                        }
                    }

                }
            }

            is Resource.Idle -> {

            }

        }
    }
}





