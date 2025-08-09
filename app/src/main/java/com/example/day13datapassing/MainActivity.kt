package com.example.day13datapassing

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //creating key
   companion object{
       const val KEY="com.example.day13datapassing.MainActivity.KEY"
   }



    override fun onCreate(savedInstanceState: Bundle?) {
        supportActionBar?.title = getString(R.string.day13)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val orderButton=findViewById<Button>(R.id.btnOrder)
        val et1=findViewById<EditText>(R.id.eT1)
        val et2=findViewById<EditText>(R.id.eT2)
        val et3=findViewById<EditText>(R.id.eT3)
        val et4=findViewById<EditText>(R.id.eT4)
        orderButton.setOnClickListener{
            val orderList = et1.text.toString() + "\n" + et2.text.toString() + "\n" + et3.text.toString() + "\n" + et4.text.toString()
            val intent = Intent(this, Order::class.java)
            intent.putExtra(KEY, orderList )
            startActivity(intent)
        }

    }
}