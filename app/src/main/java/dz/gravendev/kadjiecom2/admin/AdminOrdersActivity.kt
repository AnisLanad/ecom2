package dz.gravendev.kadjiecom2.admin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.AdminOrdersAdapter
import dz.gravendev.kadjiecom2.databinding.ActivityAdminOrdersBinding
import dz.gravendev.kadjiecom2.models.Order

class AdminOrdersActivity : AppCompatActivity() {
    lateinit var binding: ActivityAdminOrdersBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAdminOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)


        retrieveOrdersFromDb()


    }

    fun retrieveOrdersFromDb(){
        Utils.ordersRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val ordersSnapshot = snapshot.children
                val ordersList = ArrayList<Order>()
                ordersSnapshot.forEach { orderSnapshot ->
                    val order = orderSnapshot.getValue<Order>()
                    ordersList.add(order!!)
                }

                binding.adminOrdersList.adapter = AdminOrdersAdapter(this@AdminOrdersActivity,ordersList)
                binding.adminOrdersList.layoutManager = LinearLayoutManager(this@AdminOrdersActivity,LinearLayoutManager.VERTICAL,false)
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
    }
}