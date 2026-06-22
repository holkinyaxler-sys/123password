package com.example.password

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var etLength: EditText
    private lateinit var etCount: EditText
    private lateinit var cbLower: CheckBox
    private lateinit var cbUpper: CheckBox
    private lateinit var cbDigits: CheckBox
    private lateinit var cbSpecial: CheckBox
    private lateinit var btnGenerate: Button
    private lateinit var tvResult: TextView

    private val lower = "abcdefghijklmnopqrstuvwxyz"
    private val upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private val digits = "0123456789"
    private val special = "!@#$%^&*"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etLength = findViewById(R.id.etLength)
        etCount = findViewById(R.id.etCount)
        cbLower = findViewById(R.id.cbLower)
        cbUpper = findViewById(R.id.cbUpper)
        cbDigits = findViewById(R.id.cbDigits)
        cbSpecial = findViewById(R.id.cbSpecial)
        btnGenerate = findViewById(R.id.btnGenerate)
        tvResult = findViewById(R.id.tvResult)

        btnGenerate.setOnClickListener {
            generatePasswords()
        }
    }

    private fun generatePasswords() {

        var symbols = ""

        if (cbLower.isChecked) symbols += lower
        if (cbUpper.isChecked) symbols += upper
        if (cbDigits.isChecked) symbols += digits
        if (cbSpecial.isChecked) symbols += special

        if (symbols.isEmpty()) {
            Toast.makeText(
                this,
                "Выберите хотя бы один тип символов",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val length = etLength.text.toString().toIntOrNull()
        val count = etCount.text.toString().toIntOrNull()

        if (length == null || length !in 6..20) {
            Toast.makeText(
                this,
                "Длина пароля должна быть от 6 до 20",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        if (count == null || count !in 1..15) {
            Toast.makeText(
                this,
                "Количество паролей должно быть от 1 до 15",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val result = StringBuilder()

        repeat(count) { index ->
            val password = StringBuilder()

            repeat(length) {
                password.append(
                    symbols[Random.nextInt(symbols.length)]
                )
            }

            result.append("${index + 1}. $password\n\n")
        }

        tvResult.text = result.toString()
    }
}