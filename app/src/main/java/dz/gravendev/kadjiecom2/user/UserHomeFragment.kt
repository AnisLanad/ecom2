package dz.gravendev.kadjiecom2.user

import android.app.ProgressDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.adapters.UserProductAdapter
import dz.gravendev.kadjiecom2.databinding.FragmentUserHomeBinding
import dz.gravendev.kadjiecom2.models.Product


class UserHomeFragment : Fragment() {

    lateinit var binding: FragmentUserHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentUserHomeBinding.inflate(layoutInflater)


        retrieveProductsFromDb()

        return binding.root
    }

    fun retrieveProductsFromDb() {
        val dialog = ProgressDialog(requireContext())
        dialog.setTitle("Getting products...")
        dialog.setMessage("Please wait")
        dialog.show()
        Utils.productsRef.addValueEventListener(object :ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productsSnapshot = snapshot.children
                val products = ArrayList<Product>()
                productsSnapshot.forEach { productSnapshot ->
                    products.add(productSnapshot.getValue<Product>()!!)
                }

                binding.userProductsList.adapter = UserProductAdapter(requireContext(), products)
                binding.userProductsList.layoutManager = GridLayoutManager(requireContext(),2)
                dialog.dismiss()

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }


}