package com.example.ozzo.regentration

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.ozzo.databinding.FragmentRegesterBinding
import com.google.firebase.auth.FirebaseAuth

class RegesterFragment : Fragment() {

    private lateinit var binding: FragmentRegesterBinding
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRegesterBinding.inflate(inflater, container, false)
        firebaseAuth = FirebaseAuth.getInstance()
        setListener()
        return binding.root
    }

    private fun setListener() {
        with(binding) {
            registerButton.setOnClickListener {
                val email = emailEditText.text.toString().trim()
                val password = passwordEditText.text.toString().trim()

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                firebaseAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(requireContext(), "Registration successful!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(
                                requireContext(),
                                "Registration failed: ${task.exception?.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                            Log.e("RegesterFragment", "Registration failed", task.exception)
                        }
                    }
            }
        }
    }
}