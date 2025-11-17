package com.example.ozzo.data.reposetory

import com.example.ozzo.data.model.UserRegistration
import com.example.ozzo.data.services.AuthService
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth

class AuthReposetory : AuthService{
    override fun userRegistration(user: UserRegistration): Task<AuthResult> {

        val pAuth = FirebaseAuth.getInstance()
        return pAuth.createUserWithEmailAndPassword(user.email, user.password)


    }

    override fun userLogin() {

    }

    override fun createUser(user: UserRegistration) {

    }
}