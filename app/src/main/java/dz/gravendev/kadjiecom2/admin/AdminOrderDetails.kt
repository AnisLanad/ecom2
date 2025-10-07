package dz.gravendev.kadjiecom2.admin

import android.os.Bundle
import android.provider.ContactsContract.Data
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.ProductAdapter
import dz.gravendev.kadjiecom2.databinding.ActivityAdminOrderDetailsBinding
import dz.gravendev.kadjiecom2.models.Order

class AdminOrderDetails : AppCompatActivity() {
    lateinit var binding : ActivityAdminOrderDetailsBinding
    lateinit var orderId: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAdminOrderDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        orderId = intent.extras!!.getString("orderId")!!


        retrieveOrderFromDb()





    }

    fun retrieveOrderFromDb(){
        Utils.ordersRef.child(orderId).addListenerForSingleValueEvent(object :ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val order = snapshot.getValue<Order>()

                binding.wilaya.text = "Wilaya: ${order!!.wilaya}"
                binding.address.text = "Address: ${order.address}"
                binding.comment.text = "Comment: ${order.comment}"
                binding.productList1.adapter = ProductAdapter(this@AdminOrderDetails,order.products)
                binding.productList1.layoutManager = GridLayoutManager(this@AdminOrderDetails,2)
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }
}