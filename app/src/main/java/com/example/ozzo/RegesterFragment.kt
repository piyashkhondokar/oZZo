package com.example.ozzo

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.ozzo.databinding.FragmentRegesterBinding
import com.google.firebase.auth.FirebaseAuth

class RegesterFragment : Fragment() {

    private var _binding: FragmentRegesterBinding? = null
    private val binding get() = _binding!!

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegesterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        firebaseAuth = FirebaseAuth.getInstance()

        binding.registerButton.setOnClickListener {
            if (binding.emailEditText.isTextEmpty() || binding.passwordEditText.isTextEmpty()) {
                Toast.makeText(requireContext(), "Email and password need to be filled up", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val email = binding.emailEditText.text.toString()
            val password = binding.passwordEditText.text.toString()

            firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(requireContext(), "Registration successful!", Toast.LENGTH_SHORT).show()

                    } else {
                        Toast.makeText(requireContext(), "Registration failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                        Log.e("RegesterFragment", "Registration failed", task.exception)
                    }
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
