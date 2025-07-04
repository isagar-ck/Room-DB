package com.example.roomdb.ui.viewModels

import android.content.Context
import android.util.Log
import android.view.View
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdb.R
import com.example.roomdb.data.local.entities.UserData
import com.example.roomdb.data.repositories.UserRepository
import com.example.roomdb.utils.checkEmailPatten
import com.example.roomdb.utils.checkNullEmptyString
import com.example.roomdb.utils.showToast
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    val userRepository: UserRepository
) : ViewModel() {

    var userName = MutableLiveData<String>()

    var email = MutableLiveData<String>()

    var password = MutableLiveData<String>()

    var cPassword = MutableLiveData<String>()

    init {
        getAllUser()
    }
    fun insert(view: View) {
        viewModelScope.launch {
            if (isValid(view.context)) {
                val userData = UserData(userName = userName.value.toString(), email = email.value.toString(), password = password.value.toString())
                withContext(Dispatchers.IO) {
                    val isUserExists = userRepository.isUserExists(email.value.toString())
                    if (isUserExists) {
                        withContext(Dispatchers.Main) {
                            view.context.showToast("User Already Register")
                        }
                        return@withContext
                    }
                    val insertUser = userRepository.insertUser(userData)
                    withContext(Dispatchers.Main) {
                        Log.e("TAG", "insert: $insertUser")
                        getAllUser()
                    }
                }
            }
        }
    }

    fun getAllUser() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val allUser = userRepository.getAllUser()
                withContext(Dispatchers.Main) {
                    Log.e("TAG", "getAllUser: $allUser" )
                }
            }
        }
    }



    fun isValid(context: Context): Boolean {
        if (userName.value.checkNullEmptyString()) {
            context.showToast(context.getString(R.string.full_name_hint))
            return  false
        }
        if (email.value.checkNullEmptyString()) {
            context.showToast(context.getString(R.string.email_hint))
            return  false
        }
        if (email.value.checkEmailPatten()) {
            context.showToast(context.getString(R.string.valid_email))
            return  false
        }
        if (password.value.checkNullEmptyString()) {
            context.showToast(context.getString(R.string.password_hint))
            return  false
        }
        if (cPassword.value.checkNullEmptyString()) {
            context.showToast(context.getString(R.string.password_hint))
            return  false
        }
        if (!cPassword.value?.trim().equals(password.value?.trim())) {
            context.showToast(context.getString(R.string.password_not_match))
            return  false
        }
        return true
    }
}