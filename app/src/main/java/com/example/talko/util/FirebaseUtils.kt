package com.example.talko.util

import com.google.firebase.auth.FirebaseAuth

object FirebaseUtils {

    fun signIn(email: String, password: String, onSuccess: () -> Unit, onFailure: (String) -> Unit) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    userId = firebaseAuth.currentUser?.uid ?: ""
                    onSuccess()
                } else {
                    onFailure(task.exception?.message ?: "Login failed")
                }
            }
    }
    fun signUp(
        username: String,
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    userId = firebaseAuth.currentUser?.uid ?: ""
                    println("Sign up successful")
                    updateUsername(username) {
                        onSuccess()
                    }
                } else {
                    println("Sign up failed: ${task.exception?.message}")
                    onFailure(task.exception?.message ?: "Sign up failed")
                }
            }
    }
}