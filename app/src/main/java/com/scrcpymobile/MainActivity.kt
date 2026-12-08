package com.scrcpymobile

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*
import android.view.ViewGroup
import android.text.InputType

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
            setBackgroundColor(Color.rgb(16, 21, 30))
        }

        val title = TextView(this).apply {
            text = "Scrcpy Mobile"
            textSize = 30f
            setTextColor(Color.WHITE)
        }

        val ip = EditText(this).apply {
            hint = "IP-адрес телефона"
            inputType = InputType.TYPE_CLASS_PHONE
        }

        val port = EditText(this).apply {
            hint = "Порт подключения ADB"
            inputType = InputType.TYPE_CLASS_NUMBER
        }

        val pairPort = EditText(this).apply {
            hint = "Порт сопряжения"
            inputType = InputType.TYPE_CLASS_NUMBER
        }

        val code = EditText(this).apply {
            hint = "Шестизначный код"
            inputType = InputType.TYPE_CLASS_NUMBER
        }

        val status = TextView(this).apply {
            text = "Устройство не подключено"
            setTextColor(Color.LTGRAY)
            textSize = 16f
        }

        val pair = Button(this).apply {
            text = "Сопряжение"
            setOnClickListener {
                status.text = "Модуль ADB TLS ещё не добавлен"
            }
        }

        val connect = Button(this).apply {
            text = "Подключиться"
            setOnClickListener {
                status.text = "Модуль scrcpy ещё не добавлен"
            }
        }

        listOf(
            title, ip, port, pairPort,
            code, pair, connect, status
        ).forEach {
            layout.addView(
                it,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        setContentView(ScrollView(this).apply {
            addView(layout)
        })
    }
}
