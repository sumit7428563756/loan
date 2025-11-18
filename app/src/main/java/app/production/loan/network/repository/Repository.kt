package app.production.loan.network.repository

import android.util.Log
import app.production.loan.network.Const.ApiConstants
import app.production.loan.network.response.GetInsuranceResponse
import app.production.loan.network.response.GetTableDataResponse
import io.ktor.client.HttpClient
import io.ktor.client.request.forms.FormDataContent
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.Parameters
import io.ktor.http.contentType
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

class LoanRepository(val client: HttpClient) {


    suspend inline fun <reified T> getTableData(
        tableName: String
    ): T? {

        return try {
            val response = client.post(ApiConstants.BASE_URL + "getTableData") {
                contentType(ContentType.Application.FormUrlEncoded)
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("tableName", tableName)
                        }
                    )
                )
            }

            val raw = response.bodyAsText()
            Log.d("LoanRepository", "Raw getTableData response: $raw")

            val json = Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            }

            json.decodeFromString<T>(raw)

        } catch (e: Exception) {
            Log.e("LoanRepository", "Error fetching table data: ${e.message}")
            null
        }
    }

    suspend fun getInsurance(): List<GetInsuranceResponse> {
        return try {
            val response = client.post(ApiConstants.BASE_URL + "getInsuranceData") {
                contentType(ContentType.Application.FormUrlEncoded)
            }

            val raw = response.bodyAsText()
            Log.d("getInsurance", "Raw response: $raw")

            val json = Json {
                ignoreUnknownKeys = true
                coerceInputValues = true
            }

            json.decodeFromString(ListSerializer(GetInsuranceResponse.serializer()), raw)

        } catch (e: Exception) {
            Log.e("getInsurance", "Error fetching data: ${e.message}")
            throw e
        }
    }
}