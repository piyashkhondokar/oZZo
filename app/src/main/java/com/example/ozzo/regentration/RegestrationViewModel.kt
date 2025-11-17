package com.example.ozzo.regentration

import androidx.lifecycle.ViewModel
import com.example.ozzo.data.model.UserRegistration
import com.example.ozzo.data.reposetory.AuthReposetory

class RegestrationViewModel : ViewModel() {

    val authReposetory = AuthReposetory()

    fun userRegistration(user: UserRegistration) {
        authReposetory.userRegistration(user).addOnSuccessListener {

        }.addOnFailureListener {

        }
    }

}