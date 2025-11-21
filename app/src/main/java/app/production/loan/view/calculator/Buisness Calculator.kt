package app.production.loan.view.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.production.loan.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessCalculatorScreen(
    navController: NavController
) {

    var principal by remember { mutableStateOf("") }
    var interest by remember { mutableStateOf("") }
    var tenure by remember { mutableStateOf("") }

    var totalPay by remember { mutableStateOf("00.00") }
    var totalInterest by remember { mutableStateOf("00.00") }
    var emi by remember { mutableStateOf("00.00") }

    val sheetState = rememberModalBottomSheetState()

    var showTenureSheet by remember { mutableStateOf(false) }
    var showTenureInput by remember { mutableStateOf(false) }
    var tenureType by remember { mutableStateOf("Years") }
    var tempTenure by remember { mutableStateOf("") }
    var tenureInMonths by remember { mutableStateOf(false) }

    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFF1E90FF), Color(0xFF00BFFF))
    )

    fun calculateEMI() {
        val p = principal.replace(",", "").toDoubleOrNull() ?: return
        val r = (interest.toDoubleOrNull() ?: return) / 12 / 100
        val enteredTenure = tenure.toIntOrNull() ?: return
        val n = if (tenureInMonths) {
            enteredTenure
        } else {
            enteredTenure * 12
        }

        val emiCalc = (p * r * Math.pow(1 + r, n.toDouble())) /
                (Math.pow(1 + r, n.toDouble()) - 1)

        val totalPayAmount = emiCalc * n
        val interestPay = totalPayAmount - p

        emi = String.format("%.2f", emiCalc)
        totalPay = String.format("%.2f", totalPayAmount)
        totalInterest = String.format("%.2f", interestPay)
    }

    fun resetAll() {
        principal = ""
        interest = ""
        tenure = ""
        totalPay = "00.00"
        totalInterest = "00.00"
        emi = "00.00"
    }

    Column(
        modifier = Modifier
            .fillMaxSize().background(Color.White)
            .padding(horizontal = 10.dp).padding(top = 30.dp)
    ) {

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
                    text = "Business Loan Calculator",
                    fontWeight = FontWeight.W600,
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }
            Spacer(modifier = Modifier.size(24.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Principal Amount
        Text("Starting Investment", fontSize = 14.sp, fontWeight = FontWeight.W600, color = Color.Black)
        OutlinedTextField(
            value = principal,
            onValueChange = { principal = it },
            placeholder = { Text("Enter Amount") },
            trailingIcon = {
                Text("₹", fontSize = 16.sp)
            },
            maxLines = 1,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,

                ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color.Gray
            )
        )

        // Interest
        Text("Last Investment",  fontSize = 14.sp, fontWeight = FontWeight.W600, color = Color.Black)
        OutlinedTextField(
            value = interest,
            onValueChange = { interest = it },
            placeholder = { Text("Enter Interest") },
            trailingIcon = {
                Text("%", fontSize = 16.sp)
            },
            maxLines = 1,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,

                ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color.Gray
            )
        )

        Text("Period {Year}", fontSize = 14.sp, fontWeight = FontWeight.W600, color = Color.Black)
        OutlinedTextField(
            value = tenure,
            onValueChange = { tenure = it },
            placeholder = { Text("Enter Year") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            maxLines = 1,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,

                ),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color.Gray
            )
        )


        Text("Period {month}", fontSize = 14.sp, fontWeight = FontWeight.W600, color = Color.Black)
        OutlinedTextField(
            value = tenure,
            onValueChange = { tenure = it },
            placeholder = { Text("Enter Month") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            maxLines = 1,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.NumberPassword,

                ),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedTextColor = Color.Black,
                focusedTextColor = Color.Black,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                unfocusedBorderColor = Color.Gray,
                focusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(24.dp))


        Box(
            modifier = Modifier
                .fillMaxWidth().padding(horizontal = 30.dp)
                .height(55.dp)
                .background(brush = gradient, shape = RoundedCornerShape(12.dp))
                .clickable { calculateEMI() },
            contentAlignment = Alignment.Center
        ) {
            Text("Calculate", color = Color.White, fontSize = 17.sp,fontWeight = FontWeight.W400)
        }

        Spacer(modifier = Modifier.height(15.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth().padding(horizontal = 30.dp)
                .height(50.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                .clickable { resetAll() },
            contentAlignment = Alignment.Center
        ) {
            Text("Reset", fontSize = 16.sp, fontWeight = FontWeight.W400, color = Color.Red)
        }



        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(
                contentColor = Color.Black,
                containerColor = Color.White
            )
        ) {
            Column(Modifier.padding(16.dp)) {

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Investment Period", color = Color.Black, fontSize = 14.sp,fontWeight = FontWeight.W400)
                    Text(totalPay,color = Color.Black, fontSize = 14.sp,fontWeight = FontWeight.W400)
                }

                Spacer(Modifier.height(10.dp))

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Gain or Loss",color = Color.Black, fontSize = 14.sp,fontWeight = FontWeight.W400)
                    Text(totalInterest,color = Color.Black, fontSize = 14.sp,fontWeight = FontWeight.W400)
                }
            }
        }
    }
}
