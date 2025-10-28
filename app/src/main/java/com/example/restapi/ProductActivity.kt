package com.example.restapi

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.restapi.databinding.ActivityProductBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // ✅ Inflate the binding
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ Initialize ViewModel
        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        // ✅ Initialize Adapter
        productAdapter = ProductAdapter(emptyList())

        // ✅ Setup RecyclerView
        binding.productRv.layoutManager = LinearLayoutManager(this)
        binding.productRv.adapter = productAdapter

        // ✅ Setup refresh button
        binding.refreshbtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // ✅ Observe product data
        productViewModel.products.observe(this) { products ->
            products?.let {
                productAdapter = ProductAdapter(it)
                binding.productRv.adapter = productAdapter
            }
        }
    }
}
