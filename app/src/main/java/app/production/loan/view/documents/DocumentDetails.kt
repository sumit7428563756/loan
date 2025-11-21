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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.ApplyOnlineButton
import app.production.loan.components.base64.Base64Image
import app.production.loan.components.base64.Base64ImageDecoder
import app.production.loan.components.base64.MixedContentParser
import app.production.loan.components.boxes.FullWidthBoxClick
import app.production.loan.components.texts.HtmlText
import app.production.loan.navigation.Screen
import app.production.loan.network.resource.Resource
import app.production.loan.network.viewModel.ViewModel
import app.production.loan.ui.theme.DeepBlue
import app.production.loan.ui.theme.Poppins
import org.koin.androidx.compose.koinViewModel

@Composable
fun DocumentDetails(
    navController: NavController,
    docId: String,
    viewModel: ViewModel = koinViewModel()
) {


    val tableState = viewModel.getTable10State.collectAsState()
    val tableStates = viewModel.getTable11State.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.getTableData10("documents")
        viewModel.getTableData11("documentsDetail")

    }

    Box(modifier = Modifier.fillMaxSize()) {

        when (val state = tableState.value) {

            is Resource.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = DeepBlue)
                }
            }

            is Resource.Error -> {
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

            is Resource.Success -> {
                val matchedItem = state.data?.message?.find { it.id == docId }

                matchedItem?.let {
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
                                        text = matchedItem.title,
                                        fontWeight = FontWeight.W600,
                                        fontSize = 16.sp,
                                        color = Color.Black
                                    )
                                }
                                Spacer(modifier = Modifier.size(24.dp))
                            }
                        }
                        val raw = matchedItem.data
                        val blocks = MixedContentParser.parse(raw)

                        items(blocks) { block ->
                            when (block.type) {

                                MixedContentParser.BlockType.TEXT -> {
                                    HtmlText(html = block.content)
                                }

                                MixedContentParser.BlockType.IMAGE -> {
                                    Base64Image(block.content)
                                }
                            }
                        }
                        item {
                            Spacer(modifier = Modifier.height(80.dp))
                        }

                    }
                } ?: run {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No data found",
                            color = Color.Red,
                            fontSize = 14.sp
                        )
                    }
                }
            }


            is Resource.Idle -> {

            }
        }

        val showButton = when (val detailsState = tableStates.value) {
            is Resource.Success -> {
                detailsState.data?.message?.any { it.documentId == docId } == true
            }

            else -> false
        }

        if (showButton) {
            ApplyOnlineButton(
                text = "Apply Online",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 60.dp)
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 50.dp)
            ) {
                navController.navigate(Screen.Pan.route)
            }
        }
    }
}




