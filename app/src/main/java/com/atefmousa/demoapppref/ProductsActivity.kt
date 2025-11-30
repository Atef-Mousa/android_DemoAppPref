package com.atefmousa.demoapppref

import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson

class ProductsActivity : AppCompatActivity() {
    lateinit var listView: ListView
    lateinit var productList: ArrayList<ProductClass>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_products)
        loadData()
    }

    private fun loadData() {
        val sharedPref = getSharedPreferences("myPrefs", Context.MODE_PRIVATE)
        val length = sharedPref.getInt("length", 0)
        productList = ArrayList()   // this will store all products
        val gson = Gson()

        for (i in 0 until length) {

            val json = sharedPref.getString(i.toString(), null)

            if (json != null) {
                val product = gson.fromJson(json, ProductClass::class.java)
                productList.add(product)   // add to array
            }
        }
        listView = findViewById(R.id.listView)
        val adapter =
            ArrayAdapter<ProductClass>(this, android.R.layout.simple_list_item_1, productList)
        listView.adapter = adapter

        listView.setOnItemClickListener { parent, view, position, id ->

            val product = productList[position]   // get clicked item

            AlertDialog.Builder(this)
                .setTitle(product.name)
                .setMessage("Price: ${product.price}\nInfo: ${product.info}")
                .setPositiveButton("OK") { dialog, _ ->
                    dialog.dismiss()
                }.setNegativeButton("Remove") { dialog, _ ->
                    removeProduct(position)
                    dialog.dismiss()
            }.show()
        }

    }
}

private fun ProductsActivity.removeProduct(position: Int) {
    val sharedPref = getSharedPreferences("myPrefs", Context.MODE_PRIVATE)
    val editor = sharedPref.edit()
    editor.remove(productList[position].id)
    editor.apply()

}
