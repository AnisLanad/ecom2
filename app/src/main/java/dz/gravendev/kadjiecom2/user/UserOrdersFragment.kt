package dz.gravendev.kadjiecom2.user

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.OrdersAdapter
import dz.gravendev.kadjiecom2.databinding.FragmentUserOrdersBinding
import dz.gravendev.kadjiecom2.models.Order

class UserOrdersFragment : Fragment() {
   lateinit var binding: FragmentUserOrdersBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentUserOrdersBinding.inflate(layoutInflater)

        retrieveOrdersFromDb()

        // Inflate the layout for this fragment
        return binding.root
    }

    fun retrieveOrdersFromDb(){
        Utils.ordersRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val ordersSnapshot = snapshot.children
                val ordersList = ArrayList<Order>()
                ordersSnapshot.forEach { orderSnapshot->
                    val order = orderSnapshot.getValue<Order>()
                    if(order!!.userId == Firebase.auth.currentUser!!.uid){
                        ordersList.add(order)
                    }
                }
            if(ordersList.isEmpty()){
                binding.noOrders.visibility = View.VISIBLE
            }else {
                binding.userOrdersList.layoutManager = LinearLayoutManager(requireContext(),LinearLayoutManager.VERTICAL,false)
                binding.userOrdersList.adapter = OrdersAdapter(requireContext(),ordersList)
                binding.noOrders.visibility = View.GONE
            }

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
    }

}