package com.example.melekhovama_02_02

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class ResultFragment : Fragment(R.layout.fragment_result) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        try {
            val number = arguments?.getString("number") ?: ""
            val from = arguments?.getString("from") ?: ""
            val to = arguments?.getString("to") ?: ""
            val result = arguments?.getString("result") ?: ""

            view.findViewById<TextView>(R.id.tvNumber).text = "Введенное число: $number"
            view.findViewById<TextView>(R.id.tvFrom).text = "Из: $from"
            view.findViewById<TextView>(R.id.tvTo).text = "В: $to"
            view.findViewById<EditText>(R.id.etResult).setText("$result $to")
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Ошибка: ${e.message}", Toast.LENGTH_LONG).show()
        }

        view.findViewById<Button>(R.id.btnRegistration).setOnClickListener {
            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }
    }
}