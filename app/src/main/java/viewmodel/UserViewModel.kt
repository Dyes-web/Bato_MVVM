package com.bato.mvvmdemo.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.bato.mvvmdemo.data.User

class UserViewModel : ViewModel() {

    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> get() = _users

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    init {
        loadUsers()
    }

    private fun loadUsers() {
        _isLoading.value = true

        // Simulate API call delay
        Thread {
            Thread.sleep(1500)

            val userList = listOf(
                User(1, "Captain Alex Bato", "alex@bato.space", "Commander", "Mars", "ONLINE"),
                User(2, "Dr. Sarah Bato", "sarah@bato.space", "Scientist", "Titan", "ONLINE"),
                User(3, "Engineer Max Bato", "max@bato.space", "Engineer", "Moon", "OFFLINE"),
                User(4, "Pilot Maya Bato", "maya@bato.space", "Pilot", "Europa", "ONLINE"),
                User(5, "Botanist Leo Bato", "leo@bato.space", "Botanist", "Mars", "ONLINE"),
                User(6, "Medic Zoe Bato", "zoe@bato.space", "Medic", "Orbital", "OFFLINE"),
                User(7, "Comm Tech Rio Bato", "rio@bato.space", "Technician", "Neptune", "ONLINE"),
                User(8, "Geologist Sam Bato", "sam@bato.space", "Geologist", "Venus", "ONLINE"),
                User(9, "Navigator Kai Bato", "kai@bato.space", "Navigator", "Jupiter", "ONLINE"),
                User(10, "Security Mia Bato", "mia@bato.space", "Security", "Mars", "OFFLINE")
            )

            _users.postValue(userList)
            _isLoading.postValue(false)
        }.start()
    }

    fun refreshUsers() {
        loadUsers()
    }
}