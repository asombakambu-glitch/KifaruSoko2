package com.example.kifarusoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //        fetch the four texts and one button using their ids

        val email= findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signupbutton= findViewById<Button>(R.id.signin)


//        set onclick listener to tje button
        signupbutton.setOnClickListener {
//            define your api
            val api = "http://asombakifaru.alwaysdata.net/api/signin"

//            define empty envelope to store user input
            val data = RequestParams()

            data.put("email", email.text.toString().trim())
            data.put("password",password.text.toString().trim())
//            trim is to remove spaces

//            define api helper

            val helper = ApiHelper(applicationContext)

//            post data using post function
            helper.post_login(api,data)


        }




    }
}








