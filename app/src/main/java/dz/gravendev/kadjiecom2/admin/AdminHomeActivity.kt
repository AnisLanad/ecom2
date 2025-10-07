package dz.gravendev.kadjiecom2.admin

import android.content.ContentValues.TAG
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.ProductAdapter
import dz.gravendev.kadjiecom2.databinding.ActivityAdminHomeBinding
import dz.gravendev.kadjiecom2.models.Product


class AdminHomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityAdminHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAdminHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        retrieveProductsFromDb()

        binding.icnAddProduct.setOnClickListener {
            val intent = Intent(this,AdminAddProductActivity::class.java)
            startActivity(intent)
        }


        binding.adminOrdersBtn.setOnClickListener {
            val intent = Intent(this,AdminOrdersActivity::class.java)
            startActivity(intent)
        }


    }


    fun retrieveProductsFromDb(){
        Utils.productsRef.addValueEventListener(object :ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val productsDataSnapshot = snapshot.children
                val products = ArrayList<Product>()

                productsDataSnapshot.forEach { productSnapshot ->
                    products.add(productSnapshot.getValue<Product>()!!)
                }

                binding.productsListRecycler.adapter = ProductAdapter(this@AdminHomeActivity,products)
                binding.productsListRecycler.layoutManager = GridLayoutManager(this@AdminHomeActivity,2)

                binding.gettingProductsText.visibility = View.GONE
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }




}