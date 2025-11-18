package app.production.loan.view.pages

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import app.production.loan.components.buttons.GradientButton
import app.production.loan.components.texts.Text1
import app.production.loan.navigation.Screen
import app.production.loan.ui.theme.Poppins


@Composable
fun Page1Screen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 20.dp).padding(bottom = 60.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.img2),
            contentDescription = "Onboarding illustration",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Assess How Much Loan You\nCan Afford",
            fontFamily = Poppins,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "based on the affordable EMI.",
            fontWeight = FontWeight.SemiBold,
            fontFamily = Poppins,
            fontSize = 16.sp,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))


        Text1(modifier = Modifier)

        Spacer(modifier = Modifier.weight(1f))

        GradientButton(
            text = "Next",
            modifier = Modifier
                .fillMaxWidth().padding(horizontal = 20.dp)
                .height(48.dp)
                .clip(RoundedCornerShape(12.dp)),
            onClick = {navController.navigate(Screen.Page2.route)}
        )
    }
}
