package com.example.midterm.cart.details


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm.cart.cart.CartActivity
import com.example.midterm.databinding.ActivityDetailsBinding

class DetailsActivity : AppCompatActivity() {

    private lateinit var viewBinding: ActivityDetailsBinding
    private val productUnitPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        viewBinding.buttonAddToCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            intent.putExtra(DETAILS_KEY, productUnitPrice)
            startActivity(intent)
        }
    }

    companion object {
        const val DETAILS_KEY = "DETAILS_KEY"
    }
}
