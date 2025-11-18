package app.production.loan.network.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.production.loan.network.repository.LoanRepository
import app.production.loan.network.resource.Resource
import app.production.loan.network.response.GetInsuranceResponse
import app.production.loan.network.response.GetTableDataResponse
import app.production.loan.network.response.GetTableDataResponse10
import app.production.loan.network.response.GetTableDataResponse11
import app.production.loan.network.response.GetTableDataResponse2
import app.production.loan.network.response.GetTableDataResponse3
import app.production.loan.network.response.GetTableDataResponse4
import app.production.loan.network.response.GetTableDataResponse5
import app.production.loan.network.response.GetTableDataResponse6
import app.production.loan.network.response.GetTableDataResponse7
import app.production.loan.network.response.GetTableDataResponse8
import app.production.loan.network.response.GetTableDataResponse9
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ViewModel(private val repository: LoanRepository) : ViewModel() {

    private val _getTableState = MutableStateFlow<Resource<GetTableDataResponse>>(Resource.Idle)
    val getTableState: StateFlow<Resource<GetTableDataResponse>> = _getTableState

    private val _getTable2State = MutableStateFlow<Resource<GetTableDataResponse2>>(Resource.Idle)
    val getTable2State: StateFlow<Resource<GetTableDataResponse2>> = _getTable2State

    private val _getTable3State = MutableStateFlow<Resource<GetTableDataResponse3>>(Resource.Idle)
    val getTable3State: StateFlow<Resource<GetTableDataResponse3>> = _getTable3State

    private val _getTable4State = MutableStateFlow<Resource<GetTableDataResponse4>>(Resource.Idle)
    val getTable4State: StateFlow<Resource<GetTableDataResponse4>> = _getTable4State

    private val _getTable5State = MutableStateFlow<Resource<GetTableDataResponse5>>(Resource.Idle)
    val getTable5State: StateFlow<Resource<GetTableDataResponse5>> = _getTable5State

    private val _getTable6State = MutableStateFlow<Resource<GetTableDataResponse6>>(Resource.Idle)
    val getTable6State: StateFlow<Resource<GetTableDataResponse6>> = _getTable6State

    private val _getTable7State = MutableStateFlow<Resource<GetTableDataResponse7>>(Resource.Idle)
    val getTable7State: StateFlow<Resource<GetTableDataResponse7>> = _getTable7State

    private val _getTable8State = MutableStateFlow<Resource<GetTableDataResponse8>>(Resource.Idle)
    val getTable8State: StateFlow<Resource<GetTableDataResponse8>> = _getTable8State

    private val _getTable9State = MutableStateFlow<Resource<GetTableDataResponse9>>(Resource.Idle)
    val getTable9State: StateFlow<Resource<GetTableDataResponse9>> = _getTable9State

    private val _getTable10State = MutableStateFlow<Resource<GetTableDataResponse10>>(Resource.Idle)
    val getTable10State: StateFlow<Resource<GetTableDataResponse10>> = _getTable10State

    private val _getTable11State = MutableStateFlow<Resource<GetTableDataResponse11>>(Resource.Idle)
    val getTable11State: StateFlow<Resource<GetTableDataResponse11>> = _getTable11State

    private val _getInsuranceState = MutableStateFlow<Resource<List<GetInsuranceResponse>>>(Resource.Idle)
    val getInsuranceState: StateFlow<Resource<List<GetInsuranceResponse>>> = _getInsuranceState


    fun getTableData(tableName: String) {
        viewModelScope.launch {
            _getTableState.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse>(tableName)

                if (response == null) {
                    _getTableState.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTableState.value = Resource.Success(response)
                } else {
                    _getTableState.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTableState.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData2(tableName: String) {
        viewModelScope.launch {
            _getTable2State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse2>(tableName)

                if (response == null) {
                    _getTable2State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable2State.value = Resource.Success(response)
                } else {
                    _getTable2State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable2State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData3(tableName: String) {
        viewModelScope.launch {
            _getTable3State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse3>(tableName)

                if (response == null) {
                    _getTable3State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable3State.value = Resource.Success(response)
                } else {
                    _getTable3State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable3State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData4(tableName: String) {
        viewModelScope.launch {
            _getTable4State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse4>(tableName)

                if (response == null) {
                    _getTable4State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable4State.value = Resource.Success(response)
                } else {
                    _getTable4State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable4State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData5(tableName: String) {
        viewModelScope.launch {
            _getTable5State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse5>(tableName)

                if (response == null) {
                    _getTable5State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable5State.value = Resource.Success(response)
                } else {
                    _getTable5State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable5State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData6(tableName: String) {
        viewModelScope.launch {
            _getTable6State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse6>(tableName)

                if (response == null) {
                    _getTable6State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable6State.value = Resource.Success(response)
                } else {
                    _getTable6State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable6State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData7(tableName: String) {
        viewModelScope.launch {
            _getTable7State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse7>(tableName)

                if (response == null) {
                    _getTable7State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable7State.value = Resource.Success(response)
                } else {
                    _getTable7State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable7State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData8(tableName: String) {
        viewModelScope.launch {
            _getTable8State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse8>(tableName)

                if (response == null) {
                    _getTable8State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable8State.value = Resource.Success(response)
                } else {
                    _getTable8State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable8State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData9(tableName: String) {
        viewModelScope.launch {
            _getTable9State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse9>(tableName)

                if (response == null) {
                    _getTable9State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable9State.value = Resource.Success(response)
                } else {
                    _getTable9State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable9State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData10(tableName: String) {
        viewModelScope.launch {
            _getTable10State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse10>(tableName)

                if (response == null) {
                    _getTable10State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable10State.value = Resource.Success(response)
                } else {
                    _getTable10State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable10State.value = Resource.Error("Failed")
            }
        }
    }

    fun getTableData11(tableName: String) {
        viewModelScope.launch {
            _getTable11State.value = Resource.Loading

            try {
                val response = repository.getTableData<GetTableDataResponse11>(tableName)

                if (response == null) {
                    _getTable11State.value = Resource.Error("Failed")
                    return@launch
                }

                if (response.status == "200") {
                    _getTable11State.value = Resource.Success(response)
                } else {
                    _getTable11State.value = Resource.Error("No Data Found")
                }

            } catch (e: Exception) {
                _getTable11State.value = Resource.Error("Failed")
            }
        }
    }

    fun getInsurance(){
        viewModelScope.launch {
            _getInsuranceState.value = Resource.Loading

            try {
                val response = repository.getInsurance()
               if (response.isNotEmpty()){
                    _getInsuranceState.value = Resource.Success(response)
               }else{
                   _getInsuranceState.value = Resource.Error("Something Error")
               }
            }catch (e: Exception) {
                _getInsuranceState.value = Resource.Error("Error")
            }
        }
    }
}