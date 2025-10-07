package dz.gravendev.kadjiecom2.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.squareup.picasso.Picasso
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.models.Product
import dz.gravendev.kadjiecom2.user.UserCartFragment
import dz.gravendev.kadjiecom2.viewHolders.ProductViewHolder

class UserCartAdapter(
    val context: Context,
    val data:ArrayList<Product>
):RecyclerView.Adapter<ProductViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        return ProductViewHolder(
            LayoutInflater.from(context).inflate(R.layout.product_item, parent,false)
        )
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.productName.text = data[position].name.toString()
        holder.productPrice.text = "${data[position].price.toString()} DZD"
        holder.productNumberOfItems.text = data[position].nbItems.toString()
        Picasso.get().load(data[position].productImage).into(holder.productImage)

        holder.deleteImage.setOnClickListener {
            Utils.cartRef.child(Firebase.auth.currentUser!!.uid).child(data[position].productId).removeValue().addOnCompleteListener { task ->
                if(task.isSuccessful){
                    val NewPrice = UserCartFragment.totalPrice - data[position].price
                    UserCartFragment.products.removeAt(position)
                    UserCartFragment.binding.cartList.adapter!!.notifyDataSetChanged()

                    UserCartFragment.totalPrice = NewPrice
                    UserCartFragment.binding.totalPrice.text = "$NewPrice DZD"

                }
            }
        }

    }

    override fun getItemCount(): Int {
        return data.size
    }
}