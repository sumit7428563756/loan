package app.production.loan.network.response

import kotlinx.serialization.Serializable

const val BASE_IMAGE_URL = "https://techcanopusdemo.com/loanNew/assets/upload/"

@Serializable
data class GetTableDataResponse11(
    val status: String,
    val message: List<TableDataItem11>? = null,
)


@Serializable
data class TableDataItem11(
    val id : String,
    val documentId : String,
    val title : String,
    val dataEnglish : String,
    val dataHindi : String
)


@Serializable
data class GetInsuranceResponse(
    val categoryId: String,
    val categoryName: String,
    val data: List<GetInsurance>? = null,
)


@Serializable
data class GetInsurance(
    val id: String,
    val title: String,
    val icon: String,
    val data: String,
) {
    val image: String?
        get() = if (!icon.isNullOrEmpty()) BASE_IMAGE_URL + icon else null
}

@Serializable
data class GetTableDataResponse10(
    val status: String,
    val message: List<TableDataItem10>? = null,
)

@Serializable
data class TableDataItem10(
    val id: String,
    val title: String,
    val icon: String,
    val data: String,
) {
    val image: String?
        get() = if (!icon.isNullOrEmpty()) BASE_IMAGE_URL + icon else null
}


@Serializable
data class GetTableDataResponse9(
    val status: String,
    val message: List<TableDataItem9>? = null,
)


@Serializable
data class TableDataItem9(
    val id: String,
    val title: String,
    val icon: String,
    val data: String,
) {
    val image: String?
        get() = if (!icon.isNullOrEmpty()) BASE_IMAGE_URL + icon else null
}

@Serializable
data class GetTableDataResponse8(
    val status: String,
    val message: List<TableDataItem8>? = null,
)

@Serializable
data class TableDataItem8(
    val id: String,
    val bankName: String,
    val image: String,
    val checkYourAccountBalance: String,
    val customerContact: String,
    val ministatementContact: String,
    val createdAt: String? = null
) {
    val fullImage: String?
        get() = if (!image.isNullOrEmpty()) BASE_IMAGE_URL + image else null
}


@Serializable
data class GetTableDataResponse7(
    val status: String,
    val message: List<TableDataItem7>? = null,
)

@Serializable
data class TableDataItem7(
    val id: String,
    val data: String,
    val data2: String
)


@Serializable
data class GetTableDataResponse6(
    val status: String,
    val message: List<TableDataItem6>? = null,
)


@Serializable
data class TableDataItem6(
    val id: String,
    val title: String,
    val icon: String,
    val data: String,
) {
    val image: String?
        get() = if (!icon.isNullOrEmpty()) BASE_IMAGE_URL + icon else null
}

@Serializable
data class GetTableDataResponse5(
    val status: String,
    val message: List<TableDataItem5>? = null,
)


@Serializable
data class TableDataItem5(
    val id: String,
    val title: String,
    val icon: String,
    val data: String,
    val createdAt: String? = null
) {
    val image: String?
        get() = if (!icon.isNullOrEmpty()) BASE_IMAGE_URL + icon else null
}


@Serializable
data class GetTableDataResponse4(
    val status: String,
    val message: List<TableDataItem4>? = null,
)

@Serializable
data class TableDataItem4(
    val id: String,
    val data: String
)

@Serializable
data class GetTableDataResponse3(
    val status: String,
    val message: List<TableDataItem3>? = null,
)


@Serializable
data class TableDataItem3(
    val id: String,
    val data: String,
    val title: String,
    val createdAt: String? = null
)

@Serializable
data class GetTableDataResponse2(
    val status: String,
    val message: List<TableDataItem2>? = null,
)

@Serializable
data class TableDataItem2(
    val id: String,
    val firstData: String,
    val secondData: String
)


@Serializable
data class GetTableDataResponse(
    val status: String,
    val message: List<TableDataItem>? = null,
)

@Serializable
data class TableDataItem(
    val id: String,
    val title: String,
    val data: String,
    val createdAt: String? = null
)