package dz.gravendev.kadjiecom2.user

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.UserCartAdapter
import dz.gravendev.kadjiecom2.databinding.FragmentUserCartBinding
import dz.gravendev.kadjiecom2.models.Product

class UserCartFragment : Fragment() {


   companion object {
       @JvmStatic
       lateinit var products: ArrayList<Product>


        @JvmStatic
       lateinit var binding: FragmentUserCartBinding

       @JvmStatic
       var totalPrice : Int = 0
   }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        products = ArrayList<Product>()
        binding = FragmentUserCartBinding.inflate(layoutInflater)

        retrieveProductsFromDb()


        binding.orderBtn.setOnClickListener {
            val intent = Intent(requireContext(),ConfirmOrderActivity::class.java)
            startActivity(intent)
        }


        return binding.root
    }

    fun retrieveProductsFromDb(){
        Utils.cartRef.child(Firebase.auth.currentUser!!.uid).addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val productsSnapshot = snapshot.children

                productsSnapshot.forEach { productSnapshot ->
                    val product = productSnapshot.getValue<Product>()
                    products.add(product!!)
                }
                if(products.isEmpty()){
                    binding.emptyCart.visibility = View.VISIBLE

                }else {
                    binding.cartList.adapter = UserCartAdapter(requireContext(),products)
                    binding.cartList.layoutManager = GridLayoutManager(requireContext(),2)
                    calculateTotalPrice(products)
                    binding.emptyCart.visibility = View.GONE

                }




            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }

    fun calculateTotalPrice(produts: ArrayList<Product>){
        totalPrice = 0
        produts.forEach { product ->
            totalPrice = totalPrice + product.price
        }

        binding.totalPrice.text = "${totalPrice} DZD"
    }




}