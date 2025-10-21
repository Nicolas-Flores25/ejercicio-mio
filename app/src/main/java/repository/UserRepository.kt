package com.nicolas.loginapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nicolas.loginapp.model.User
import com.nicolas.loginapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class UserRepository {

    private val _user = MutableLiveData<User?>()
    val user: LiveData<User?> get() = _user

    fun getUser(username: String) {
        val call = RetrofitClient.instance.getUser(username)
        call.enqueue(object : Callback<User> {
            override fun onResponse(call: Call<User>, response: Response<User>) {
                if (response.isSuccessful) {
                    _user.postValue(response.body())
                } else {
                    _user.postValue(null)
                }
            }

            override fun onFailure(call: Call<User>, t: Throwable) {
                _user.postValue(null)
            }
        })
    }

    fun registerUser(user: User, onResult: (Boolean) -> Unit) {
        val call = RetrofitClient.instance.registerUser(user)
        call.enqueue(object : Callback<User> {
            override fun onResponse(call: Call<User>, response: Response<User>) {
                onResult(response.isSuccessful)
            }

            override fun onFailure(call: Call<User>, t: Throwable) {
                onResult(false)
            }
        })
    }
}
