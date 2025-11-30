package com.atefmousa.demoapppref

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson

class MainActivity : AppCompatActivity() {
    lateinit var name: EditText
    lateinit var price: EditText
    lateinit var info: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val save_button: Button = findViewById(R.id.save_button)
        save_button.setOnClickListener {
            saveProduct()

        }

        val see_button: Button = findViewById(R.id.see_button)
        see_button.setOnClickListener {
            val intent = Intent(this, ProductsActivity::class.java)
            startActivity(intent)

        }
    }
}

private fun MainActivity.saveProduct() {
    name = findViewById(R.id.Name)
    price = findViewById(R.id.Price)
    info = findViewById(R.id.Info)

    val sharedPref = getSharedPreferences("myPrefs", Context.MODE_PRIVATE)
    val length = sharedPref.getInt("length", 0)
    val editor = sharedPref.edit()
    editor.putInt("length", length + 1)
    editor.apply()

    val product =
        ProductClass(name.text.toString(), price.text.toString().toInt(), info.text.toString(),length.toString())
    val gson = Gson()
    val json = gson.toJson(product)


    editor.putString((length).toString(), json)
    editor.apply()
    Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()

}
