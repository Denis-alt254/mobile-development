package com.example.autocomplete

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ListView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

//        Getting elements from xml
        val c = findViewById<AutoCompleteTextView>(R.id.county)
        val spinner = findViewById<Spinner>(R.id.spinner)
        val listView = findViewById<ListView>(R.id.listView)
        val btnDate = findViewById<Button>(R.id.btnDate)

//        Creating data
        val counties = arrayOf("Nairobi", "Kiambu", "Mombasa", "Kisumu", "Nakuru")
        val items = arrayOf("Nairobi", "Kiambu", "Mombasa", "Kisumu", "Nakuru")
        val fruits = arrayOf("Oranges", "Pinaples", "Bananas", "Apples", "Mangoes")

//        Creatind adapters
        val a = ArrayAdapter(this, android.R.layout.simple_list_item_1, counties)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, items)
        val listadapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, fruits)

//        Attaching adapters to elements
        c.setAdapter(a)
        spinner.adapter = adapter
        listView.adapter = listadapter
    }
}