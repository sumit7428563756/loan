package app.production.loan.navigation


import AadharDocument
import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import app.production.loan.view.Creditcard.CreditCard
import app.production.loan.view.aadhar.AadharDoc
import app.production.loan.view.bank.BankBalance
import app.production.loan.view.bank.BankDetails
import app.production.loan.view.calculator.BusinessCalculatorScreen
import app.production.loan.view.calculator.FDCalculatorScreen
import app.production.loan.view.calculator.HomeLoanEmiCalculatorScreen
import app.production.loan.view.calculator.RDCalculatorScreen
import app.production.loan.view.creditScore.CardValidator
import app.production.loan.view.creditScore.CreditDetails
import app.production.loan.view.creditScore.CreditIntro
import app.production.loan.view.creditScore.CreditScore
import app.production.loan.view.creditScore.CreditScore2
import app.production.loan.view.creditScore.DocumentDetails
import app.production.loan.view.creditScore.ValidatorDetails
import app.production.loan.view.documents.Documents
import app.production.loan.view.epf.EpfService
import app.production.loan.view.epf.EpfService2
import app.production.loan.view.home.HomeScreen
import app.production.loan.view.insurance.Insurance
import app.production.loan.view.insurance.InsuranceDetails
import app.production.loan.view.loanType.LoanDetails
import app.production.loan.view.loanType.LoanType
import app.production.loan.view.mutual.MutualFunds
import app.production.loan.view.mutual.MutualFunds2
import app.production.loan.view.pages.Page1Screen
import app.production.loan.view.pages.Page2Screen
import app.production.loan.view.pages.Page3Screen
import app.production.loan.view.pages.Page4Screen
import app.production.loan.view.pages.Page5Screen
import app.production.loan.view.pages.Page6Screen
import app.production.loan.view.pan.Pan
import app.production.loan.view.pan.PanDocument
import kotlinx.coroutines.delay

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Page1.route
    ) {
        composable(Screen.Page1.route) { Page1Screen(navController) }
        composable(Screen.Page2.route) { Page2Screen(navController) }
        composable(Screen.Page3.route) { Page3Screen(navController) }
        composable(Screen.Page4.route) { Page4Screen(navController) }
        composable(Screen.Page5.route) { Page5Screen(navController) }
        composable(Screen.Page6.route) { Page6Screen(navController) }
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Bank.route) { BankBalance(navController) }
        composable(Screen.Loan.route) { LoanType(navController) }
        composable(Screen.Aadhar.route) { AadharDocument(navController) }
        composable(Screen.Mutual.route) { MutualFunds(navController) }
        composable(Screen.Mutual2.route) { MutualFunds2(navController) }
        composable(Screen.EPF.route) { EpfService(navController) }
        composable(Screen.Credit.route) { CreditScore(navController) }
        composable(Screen.CreditIntro.route) { CreditIntro(navController) }
        composable(Screen.CreditScore.route) { CreditScore2(navController) }
        composable(Screen.CreditValidator.route) { CardValidator(navController) }
        composable(Screen.CreditCard.route) { CreditCard(navController) }
        composable(Screen.Document.route) { Documents(navController) }
        composable(Screen.Insurance.route) { Insurance(navController) }
        composable(Screen.Pan.route) { Pan(navController) }
        composable(Screen.Calculator.route) { HomeLoanEmiCalculatorScreen(navController) }
        composable(Screen.Calculator2.route) { FDCalculatorScreen(navController) }
        composable(Screen.Calculator3.route) { RDCalculatorScreen(navController) }
        composable(Screen.Calculator4.route) { BusinessCalculatorScreen(navController) }

        composable(
            route = Screen.AadharDetail.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val aadharId = backStackEntry.arguments?.getString("id") ?: ""
            AadharDoc(navController, aadharId = aadharId)
        }

        composable(
            route = Screen.EPF2.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val epfId = backStackEntry.arguments?.getString("id") ?: ""
            EpfService2(navController, epfId = epfId)
        }

        composable(
            route = Screen.CreditScore2.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val creditId = backStackEntry.arguments?.getString("id") ?: ""
            CreditDetails(navController, creditId = creditId)
        }

        composable(
            route = Screen.BankDetails.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val bankId = backStackEntry.arguments?.getString("id") ?: ""
            BankDetails(navController, bankId = bankId)
        }

        composable(
            route = Screen.LoanDetails.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val loanId = backStackEntry.arguments?.getString("id") ?: ""
            LoanDetails(navController, loanId = loanId)
        }

        composable(
            route = Screen.DocDetails.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val docId = backStackEntry.arguments?.getString("id") ?: ""
            DocumentDetails(navController, docId = docId)
        }

        composable(
            route = Screen.InsuranceDetails.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val insuranceId = backStackEntry.arguments?.getString("id") ?: ""
            InsuranceDetails(navController, insuranceId = insuranceId)
        }

        composable(
            route = Screen.PanDoc.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val panId = backStackEntry.arguments?.getString("id") ?: ""
            PanDocument(navController, panId = panId)
        }

        composable(
            route = Screen.ValidDoc.route,
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val validId = backStackEntry.arguments?.getString("id") ?: ""
            ValidatorDetails(navController, validId = validId)
        }


    }
}


sealed class Screen(val route: String, val label: String) {
    object Page1 : Screen("page1", "Page1")
    object Page2 : Screen("page2", "Page2")
    object Page3 : Screen("page3", "Page3")
    object Page4 : Screen("page4", "Page4")
    object Page5 : Screen("page5", "Page5")
    object Page6 : Screen("page6", "Page6")
    object Home : Screen("home", "Home")
    object Bank : Screen("bank", "Bank")
    object Document : Screen("document", "Document")
    object Loan : Screen("loan", "Loan")
    object EPF : Screen("epf", "EPF")
    object Mutual : Screen("mutual", "Mutual")
    object Mutual2 : Screen("mutual2", "Mutual2")
    object Credit : Screen("credit", "Credit")
    object CreditIntro : Screen("creditIntro", "CreditIntro")
    object CreditValidator : Screen("creditValidator", "CreditValidator")
    object CreditScore : Screen("creditScore", "CreditScore")
    object CreditCard : Screen("creditCard", "CreditCard")
    object Insurance : Screen("insurance", "Insurance")
    object Calculator : Screen("calculator", "Calculator")
    object Calculator2 : Screen("calculator2", "Calculator2")
    object Calculator3 : Screen("calculator3", "Calculator3")
    object Calculator4 : Screen("calculator4", "Calculator4")
    object Pan : Screen("pan", "Pan")
    object Aadhar : Screen("aadhar", "Aadhar")
    object AadharDetail : Screen("aadharDetail/{id}", "AadharDetail") {
        fun createRoute(id: String) = "aadharDetail/$id"
    }

    object EPF2 : Screen("epf2/{id}", "EPF2") {
        fun createRoute(id: String) = "epf2/$id"
    }

    object CreditScore2 : Screen("creditScore2/{id}", "CreditScore2") {
        fun createRoute(id: String) = "creditScore2/$id"
    }

    object BankDetails : Screen("bankDetails/{id}", "BankDetails") {
        fun createRoute(id: String) = "bankDetails/$id"
    }

    object LoanDetails : Screen("loanDetails/{id}", "LoanDetails") {
        fun createRoute(id: String) = "loanDetails/$id"
    }

    object DocDetails : Screen("docDetails/{id}", "DocDetails") {
        fun createRoute(id: String) = "docDetails/$id"
    }

    object InsuranceDetails : Screen("insuranceDetails/{id}", "InsuranceDetails") {
        fun createRoute(id: String) = "insuranceDetails/$id"
    }

    object PanDoc : Screen("panDoc/{id}", "PanDoc") {
        fun createRoute(id: String) = "panDoc/$id"
    }

    object  ValidDoc : Screen("validDoc/{id}", "ValidDoc") {
        fun createRoute(id: String) = "validDoc/$id"
    }

}