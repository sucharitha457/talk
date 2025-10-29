package com.example.talko.util

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

val firebaseAuth = FirebaseAuth.getInstance()
private val fireDB = FirebaseDatabase.getInstance()

var userId = firebaseAuth.currentUser?.uid ?: ""

sealed class State {
    data class Success(val message: String) : State()
    data class Failure(val message: String) : State()
}

fun updateUsername(username: String, onComplete: () -> Unit = {}) {
    val userId = firebaseAuth.currentUser?.uid ?: ""
    if (userId.isEmpty()) {
        println("❌ Cannot update username: userId is empty")
        onComplete()
        return
    }

    val userRef = fireDB.getReference("users").child(userId)
    println("🔁 Updating username for userId: $userId")

    userRef.child("username").setValue(username)
        .addOnCompleteListener { task ->
            if (task.isSuccessful) {
                println("✅ Username updated successfully to: $username")
            } else {
                println("❌ Failed to update username: ${task.exception?.message}")
            }
            onComplete()
        }
}

fun getUsername(callback: (String?) -> Unit) {
    val userId = firebaseAuth.currentUser?.uid ?: ""
    if (userId.isEmpty()) {
        println("❌ Cannot get username: userId is empty")
        callback(null)
        return
    }

    val userRef = fireDB.getReference("users").child(userId)
    println("🔁 Getting username for userId: $userId")

    userRef.get()
        .addOnSuccessListener { snapshot ->
            val name = snapshot.child("username").getValue(String::class.java)
            println("✅ Fetched username: $name")
            callback(name)
        }
        .addOnFailureListener { e ->
            println("❌ Failed to fetch username: ${e.message}")
            callback(null)
        }
}
