package com.reallycheat.client

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    private val purple = Color.rgb(145, 70, 255)
    private val background = Color.rgb(13, 13, 20)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(background)
            setPadding(22, 30, 22, 20)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                setPadding(12, 14, 12, 14)
            }
            content.addView(view)
        }

        fun addButton(name: String, description: String) {
            val button = TextView(this).apply {
                text = "●  $name"
                textSize = 17f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(35, 29, 49))
                setPadding(18, 18, 18, 18)
                setOnClickListener {
                    text = if (text.startsWith("●")) {
                        "✓  $name"
                    } else {
                        "●  $name"
                    }
                }
            }
            content.addView(button)
            addText(description, 12f, Color.LTGRAY)
        }

        addText("REALLY CHEAT", 28f, purple)
        addText("Minecraft Client • 1.21 – 1.21.11", 14f, Color.WHITE)
        addText("VISUALS", 18f, purple)
        addButton("Fullbright", "Настройка яркости интерфейса клиента")
        addButton("Custom Crosshair", "Перекрестие прицела")
        addButton("HUD", "Отображение информации на экране")
        addText("PERFORMANCE", 18f, purple)
        addButton("FPS Boost", "Профиль настроек производительности")
        addButton("Low Particles", "Уменьшение количества частиц")
        addButton("Entity Optimization", "Настройки отображения сущностей")
        addText("PLAYER", 18f, purple)
        addButton("Sprint Toggle", "Переключатель спринта")
        addText("REALLY CHEAT • BUILD 0.1", 12f, Color.GRAY)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }
}
