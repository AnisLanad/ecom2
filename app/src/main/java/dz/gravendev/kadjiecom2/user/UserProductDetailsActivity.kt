package dz.gravendev.kadjiecom2.user

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import com.squareup.picasso.Picasso
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.databinding.ActivityForgotPasswordBinding
import dz.gravendev.kadjiecom2.databinding.ActivityUserProductDetailsBinding
import dz.gravendev.kadjiecom2.models.Product

class UserProductDetailsActivity : AppCompatActivity() {
    lateinit var binding: ActivityUserProductDetailsBinding
    lateinit var productId: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        productId = intent.extras!!.getString("productId")!!

        retrieveProductFromDb()

        binding = ActivityUserProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    fun retrieveProductFromDb(){
        Utils.productsRef.child(productId).addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val product = snapshot.getValue<Product>()!!
                binding.productDetailsName.text = product.name
                binding.productDetailsPrice.text = "${product.price} DZD"
                binding.productDetailsDescription.text = product.description
                Picasso.get().load(product.productImage).into(binding.productDetailsImage)
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }
}