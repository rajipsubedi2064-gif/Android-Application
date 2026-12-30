package com.example.myapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.UserModel
import com.example.myapplication.repository.UserRepo

class UserViewModel(val repo: UserRepo) : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _user = MutableLiveData<UserModel?>()
    val user: MutableLiveData<UserModel?> get() = _user

    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: MutableLiveData<List<UserModel>?> get() = _allUsers

    private val _userId = MutableLiveData<String?>()
    val userId: MutableLiveData<String?> get() = _userId

    fun getCurrentUser() {
        try {
            _loading.value = true;
            val response = repo.getCurrentUser()
            if (response != null) {
                _userId.value = response
            }
        }
        finally {
            _loading.postValue(false)
        }

    }

    // authentication methods
    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.login(email, password) { success, msg ->
                callback(success, msg)
            }
        }
        finally {
            _loading.postValue(false)
        }
    }

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.register(email, password) { success, msg, userId ->
                callback(success, msg, userId)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun logout(
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.logout { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.forgetPassword(email) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun addUserToDatabase(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.addUserToDatabase(id, model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.getUserById(id) { success, msg, user ->
                if (user != null) {
                    _user.postValue(user)
                }
                callback(success, msg, user)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getAllUser(
        callback: (Boolean, String, List<UserModel>?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.getAllUser { success, msg, list ->
                if (list != null) {
                    _allUsers.postValue(list)
                }
                callback(success, msg, list)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun editProfile(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.editProfile(id, model) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun deleteUser(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        try {
            repo.deleteUser(id) { success, msg ->
                callback(success, msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
}

