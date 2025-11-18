package app.production.loan.view.creditScore

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.boxes.ImgFullWidthBoxClick
import app.production.loan.navigation.Screen
import app.production.loan.ui.theme.Poppins

@Composable
fun CreditScore(navController: NavController) {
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
                        text = "Select Your Type",
                        fontWeight = FontWeight.W600,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                }
                Spacer(modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        item {
            Image(
                painter = painterResource(id = R.drawable.img_bank),
                contentDescription = "img",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
            )
        }

        item {
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.atm_card),
                name = "Credit Card Validator"
            ) {
                navController.navigate(Screen.CreditValidator.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.speedometer),
                name = "Credit Score"
            ) {
                navController.navigate(Screen.CreditScore.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.idea),
                name = "Introduction"
            ) {
                navController.navigate(Screen.CreditIntro.route)
            }
            Spacer(modifier = Modifier.height(5.dp))
        }
    }
}