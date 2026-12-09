package com.example.melekhovama_02_02

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnStart = view.findViewById<Button>(R.id.btnStart)

        btnStart.setOnClickListener {
            try {
                val login = etLogin.text.toString().trim()
                val password = etPassword.text.toString().trim()

                if (login.isEmpty() || password.isEmpty()) {
                    showDialog("Введите логин и пароль")
                    return@setOnClickListener
                }

                val prefs = requireContext().getSharedPreferences("auth", Context.MODE_PRIVATE)
                val savedLogin = prefs.getString("login", null)
                val savedPassword = prefs.getString("password", null)

                if (savedLogin == null || savedPassword == null) {
                    prefs.edit()
                        .putString("login", login)
                        .putString("password", password)
                        .apply()
                    openNext()
                } else if (login == savedLogin && password == savedPassword) {
                    openNext()
                } else {
                    Toast.makeText(requireContext(), "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Ошибка: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun openNext() {
        (requireActivity() as MainActivity).openFragment(ConvertFragment())
    }

    private fun showDialog(message: String) {
        AlertDialog.Builder(requireContext())
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}