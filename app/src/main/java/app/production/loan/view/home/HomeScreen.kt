package app.production.loan.view.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.boxes.FullWidthBox2
import app.production.loan.components.boxes.FullWidthBox3
import app.production.loan.components.boxes.ImgFullWidthBoxClick
import app.production.loan.components.boxes.RectangleBoxClick
import app.production.loan.navigation.Screen
import app.production.loan.ui.theme.Poppins

@Composable
fun HomeScreen(navController: NavController) {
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
            Text(
                "Loan - EMI Loan Calculator",
                fontWeight = FontWeight.SemiBold,
                color = Color.Black,
                fontSize = 20.sp
            )
        }

        item {
            FullWidthBox2 {
                navController.navigate(Screen.Loan.route)
            }
        }
        item {
            FullWidthBox3 {
                navController.navigate(Screen.Calculator.route)
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RectangleBoxClick(
                    painterResource(R.drawable.img7),
                    name = "Instant Aadhar\n Loan"
                ) { navController.navigate(Screen.Aadhar.route) }

                RectangleBoxClick(
                    painterResource(R.drawable.profit),
                    name = "Mutual Fund"
                ) { navController.navigate(Screen.Mutual.route) }

                RectangleBoxClick(
                    painterResource(R.drawable.bank),
                    name = "Bank\n Balance"
                ) {
                    navController.navigate(Screen.Bank.route)
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                RectangleBoxClick(
                    painterResource(R.drawable.share__2_),
                    name = "EPF Service"
                ) { navController.navigate(Screen.EPF.route) }

                RectangleBoxClick(
                    painterResource(R.drawable.speedometer),
                    name = "Credit Score"
                ) { navController.navigate(Screen.Credit.route) }

                RectangleBoxClick(
                    painterResource(R.drawable.atm_card),
                    name = "Credit Card"
                ) {
                    navController.navigate(Screen.CreditCard.route)
                }
            }
        }

        item {
            Text(
                "More Options",
                fontSize = 20.sp,
                fontWeight = FontWeight.W600,
                color = Color.Black,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.calculator),
                name = "FD Calculator"
            ) {
                navController.navigate(Screen.Calculator2.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.calculator),
                name = "RD Calculator"
            ) {
                navController.navigate(Screen.Calculator3.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.signing),
                name = "Business Loan"
            ) {
                navController.navigate(Screen.Calculator4.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.documentation),
                name = "Documents"
            ) {
                navController.navigate(Screen.Document.route)
            }
            Spacer(modifier = Modifier.height(10.dp))
            ImgFullWidthBoxClick(
                icon = painterResource(R.drawable.insurance),
                name = "Insurance"
            ) {
                navController.navigate(Screen.Insurance.route)
            }
        }
        item {
            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}
