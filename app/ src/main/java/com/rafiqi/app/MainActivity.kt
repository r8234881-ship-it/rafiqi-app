package com.rafiqi.app

import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            setBackgroundColor(android.graphics.Color.rgb(248, 245, 238))
        }

        val title = TextView(this).apply {
            text = "رفيقي"
            textSize = 34f
            gravity = Gravity.CENTER
            setTextColor(android.graphics.Color.rgb(65, 58, 48))
        }

        val subtitle = TextView(this).apply {
            text = "رفيقك إلى العلم النافع"
            textSize = 18f
            gravity = Gravity.CENTER
            setTextColor(android.graphics.Color.rgb(120, 105, 82))
        }

        layout.addView(title)
        layout.addView(subtitle)
        setContentView(layout)
    }
}
