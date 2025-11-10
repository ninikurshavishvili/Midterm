package com.example.midterm.cart.status

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm.databinding.ActivityStatusBinding

class ActivityStatus : AppCompatActivity() {

    private lateinit var viewBinding: ActivityStatusBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityStatusBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        viewBinding.root.setOnClickListener {
            Toast.makeText(this, "Flow finished", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
