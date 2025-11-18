package app.production.loan.view.pages

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R
import app.production.loan.components.boxes.ImgBoxClick
import app.production.loan.components.buttons.GradientButton
import app.production.loan.components.texts.Text2
import app.production.loan.components.texts.Text4
import app.production.loan.navigation.Screen
import app.production.loan.ui.theme.Poppins


@Composable
fun Page2Screen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 10.dp)
            .padding(bottom = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.img3),
            contentDescription = "Onboarding illustration",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth().padding(horizontal = 20.dp)
                .padding(top = 8.dp)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "EMI Charts & Schedule - View",
            fontFamily = Poppins,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "amortization chart with payment schedule.",
            fontWeight = FontWeight.SemiBold,
            fontFamily = Poppins,
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text2(modifier = Modifier)

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Why an Instant Loan Works for You",
            fontWeight = FontWeight.SemiBold,
            fontFamily = Poppins,
            fontSize = 14.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ImgBoxClick(painterResource(R.drawable.collateral), name = "Collateral Free") { }
            ImgBoxClick(painterResource(R.drawable.signing), name = "High Value Loan") { }
        }
        Spacer(modifier = Modifier.height(5.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ImgBoxClick(painterResource(R.drawable.term_loan), name = "Free Repayment") { }
            ImgBoxClick(painterResource(R.drawable.high_price), name = "Affordable Rates    ") { }
        }
        Spacer(modifier = Modifier.weight(1f))

        GradientButton(
            text = "Continue",
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(48.dp)
                .clip(RoundedCornerShape(12.dp)),
            onClick = { navController.navigate(Screen.Page3.route)}
        )
    }
}
