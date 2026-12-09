package com.example.melekhovama_02_02

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.math.BigDecimal
import java.math.MathContext

class ConvertFragment : Fragment(R.layout.fragment_convert) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etNumber = view.findViewById<EditText>(R.id.etNumber)
        val etResult = view.findViewById<EditText>(R.id.etResult)
        val spFrom = view.findViewById<Spinner>(R.id.spFrom)
        val spTo = view.findViewById<Spinner>(R.id.spTo)
        val btnCalc = view.findViewById<Button>(R.id.btnCalc)

        val adapter = ArrayAdapter.createFromResource(
            requireContext(), R.array.units, R.layout.spinner_item
        )
        adapter.setDropDownViewResource(R.layout.spinner_item)
        spFrom.adapter = adapter
        spTo.adapter = adapter
        spTo.setSelection(1)

        btnCalc.setOnClickListener {
            try {
                val text = etNumber.text.toString().trim().replace(',', '.')
                if (text.isEmpty()) {
                    Toast.makeText(requireContext(), "Введите число", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val number = BigDecimal(text)
                if (number.signum() < 0) {
                    Toast.makeText(requireContext(), "Число не может быть отрицательным", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val fromIndex = spFrom.selectedItemPosition
                val toIndex = spTo.selectedItemPosition

                val factor = BigDecimal(1024).pow(Math.abs(fromIndex - toIndex))
                val result = if (fromIndex >= toIndex) {
                    number.multiply(factor)
                } else {
                    number.divide(factor, MathContext.DECIMAL64)
                }
                val resultText = result.stripTrailingZeros().toPlainString()

                etResult.setText(resultText)

                val fragment = ResultFragment().apply {
                    arguments = Bundle().apply {
                        putString("number", text)
                        putString("from", spFrom.selectedItem.toString())
                        putString("to", spTo.selectedItem.toString())
                        putString("result", resultText)
                    }
                }
                (requireActivity() as MainActivity).openFragment(fragment)

            } catch (e: NumberFormatException) {
                Toast.makeText(requireContext(), "Некорректное число", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Ошибка: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}