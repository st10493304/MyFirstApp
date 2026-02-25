package com.example.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }//ViewCompat
        //Code goes here vvv
        //Declarations
        val edtName = findViewById<EditText>(R.id.edtMainName)
        val edtAge = findViewById<EditText>(R.id.edtNumMainAge)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)
        //Variables
        //variable varName: DataType (optional) = value
        var name: String = "User"
        var age: Int = 0
        val greet: String = "Hello"
        //Logic
        //button click
        btnConfirm.setOnClickListener()//tap the button
        {
            //varName = ElementWhereTheValueIsStored.WhereToFindTheValue.ConvertToString()
            name = edtName.text.toString()
            age = edtAge.text.toString().toInt()
            //Process information
            tvTitle.text = "$greet $name"
            Toast.makeText(this, "$age years old", Toast.LENGTH_SHORT).show()
            edtName.text.clear()
            edtAge.text.clear()
        }//btnConfirm.setOnClickListener
         //Code goes here ^^^
    }//override fun onCreate
}// class MainActivity
//data classes go here vvv