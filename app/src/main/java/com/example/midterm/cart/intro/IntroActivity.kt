package com.example.midterm.cart.intro

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm.cart.details.DetailsActivity
import com.example.midterm.databinding.ActivityIntroBinding

class IntroActivity : AppCompatActivity() {

    private lateinit var viewBinding: ActivityIntroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityIntroBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        viewBinding.buttonStartShopping.setOnClickListener {
            startActivity(Intent(this, DetailsActivity::class.java))
        }
    }
}
