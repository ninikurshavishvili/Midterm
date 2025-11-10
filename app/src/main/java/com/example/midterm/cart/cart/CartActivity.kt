package com.example.midterm.cart.cart

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.midterm.R
import com.example.midterm.cart.details.DetailsActivity.Companion.DETAILS_KEY
import com.example.midterm.cart.status.ActivityStatus
import com.example.midterm.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var viewBinding: ActivityCartBinding
    private var unitPrice: Int = 0
    private var quantity: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewBinding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(viewBinding.root)

        unitPrice = intent.getIntExtra(DETAILS_KEY, 0)
        bindInitialValues()
        setupClicks()
    }

    @SuppressLint("StringFormatInvalid")
    private fun bindInitialValues() {
        viewBinding.textUnitPrice.text = "$unitPrice$"
        viewBinding.textQuantity.text = quantity.toString()
        viewBinding.textTotalPrice.text = "${unitPrice * quantity}$"
        viewBinding.textSubtotalTotal.text = getString(R.string.subtotal_items, quantity.toString())
    }

    @SuppressLint("StringFormatInvalid")
    private fun setupClicks() {
        viewBinding.buttonPlus.setOnClickListener {
            quantity += 1
            viewBinding.textQuantity.text = quantity.toString()
            viewBinding.textTotalPrice.text = "${unitPrice * quantity}$"
            viewBinding.textSubtotalTotal.text =
                getString(R.string.subtotal_items, quantity.toString())
        }

        viewBinding.buttonMinus.setOnClickListener {
            if (quantity > 1) {
                quantity -= 1
                viewBinding.textQuantity.text = quantity.toString()
                viewBinding.textTotalPrice.text = "${unitPrice * quantity}$"
                viewBinding.textSubtotalTotal.text =
                    getString(R.string.subtotal_items, quantity.toString())
            }
        }

        viewBinding.buttonBack.setOnClickListener {
            finish()
        }

        viewBinding.buttonPlaceOrder.setOnClickListener {
            startActivity(Intent(this, ActivityStatus::class.java))
        }
    }
}
