package app.production.loan.components.boxes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.production.loan.R
import app.production.loan.ui.theme.DeepBlue
import app.production.loan.ui.theme.Poppins
import coil.compose.AsyncImage

@Composable
fun FullWidthBox(name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                name,
                fontSize = 12.sp,
                fontWeight = FontWeight.W600,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun FullWidthBox2(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(horizontal = 10.dp, vertical = 5.dp)
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = DeepBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp).padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column( modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start) {
                Text(
                    "Loan Type",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W600,
                    color = Color.White
                )
                Text(
                    text = buildAnnotatedString {
                        append("Explore various Loan Type Tailored to different ")
                        append("Needs, from homeownership to personal ")
                        append("Aspiration. ")
                    },
                    fontSize = 10.sp,
                    lineHeight = 10.sp,
                    fontWeight = FontWeight.W400,
                    color = Color.White,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth().padding(end = 60.dp)
                )
            }
            Icon(
                painter = painterResource(R.drawable.next),
                contentDescription = "next",
                tint = Color.White,
                modifier = Modifier.size(40.dp).align(Alignment.CenterVertically)
            )
        }
    }
}


@Composable
fun ImgFullWidthBoxClick3(icon: String, name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = icon,
                    contentDescription = name,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    name,
                    color = Color.Black,
                    fontWeight = FontWeight.W400,
                    fontSize = 16.sp
                )
            }
            Icon(
                painter = painterResource(R.drawable.right),
                contentDescription = "icon",
                tint = Color.Unspecified,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}


@Composable
fun ImgFullWidthBoxClick2(icon: String, name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = icon,
                    contentDescription = name,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    name,
                    color = Color.Black,
                    fontWeight = FontWeight.W400,
                    fontSize = 16.sp
                )
            }
            Icon(
                painter = painterResource(R.drawable.right),
                contentDescription = "icon",
                tint = Color.Unspecified,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}


@Composable
fun BankDetailsBox(name: String, onCall: () -> Unit, onShare: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                name,
                color = Color.Black,
                fontWeight = FontWeight.W400,
                fontSize = 16.sp
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter =painterResource(R.drawable.viber),
                    contentDescription = "icon",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp).clickable(onClick = onCall)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Icon(
                    painter = painterResource(R.drawable.share),
                    contentDescription = "icon",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp).clickable(onClick = onShare)
                )
            }
        }
    }
}


@Composable
fun ImgFullWidthBoxClick(icon: Painter, name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = icon,
                    contentDescription = "icon",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    name,
                    color = Color.Black,
                    fontWeight = FontWeight.W400,
                    fontSize = 16.sp
                )
            }
            Icon(
                painter = painterResource(R.drawable.right),
                contentDescription = "icon",
                tint = Color.Unspecified,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}


@Composable
fun FullWidthBoxClick(name: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .shadow(8.dp, shape = RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                name,
                color = Color.Black,
                fontWeight = FontWeight.W400,
                fontSize = 16.sp
            )
            Icon(
                painter = painterResource(R.drawable.right),
                contentDescription = "icon",
                tint = Color.Unspecified,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}


@Composable
fun FullWidthBox3(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(horizontal = 10.dp, vertical = 5.dp)
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = DeepBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp).padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Start) {
                Text(
                    "EMI Calculator",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W600,
                    color = Color.White
                )
                Text(
                    text = buildAnnotatedString {
                        append("The Formula For Calculating EMI is commonly ")
                        append("based on the loan amount, interest rate & loan ")
                        append("tenure. ")
                    },
                    fontSize = 10.sp,
                    lineHeight = 10.sp,
                    fontWeight = FontWeight.W400,
                    color = Color.White,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.fillMaxWidth().padding(end = 50.dp)
                )
            }
            Icon(
                painter = painterResource(R.drawable.next),
                contentDescription = "next",
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )
        }
    }
}