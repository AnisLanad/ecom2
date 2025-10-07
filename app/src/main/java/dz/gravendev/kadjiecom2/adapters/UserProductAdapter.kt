package dz.gravendev.kadjiecom2.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.squareup.picasso.Picasso
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.models.Product
import dz.gravendev.kadjiecom2.user.UserProductDetailsActivity
import dz.gravendev.kadjiecom2.viewHolders.UserProductsViewHolder

class UserProductAdapter(
    val context : Context,
    val data: ArrayList<Product>
):RecyclerView.Adapter<UserProductsViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserProductsViewHolder {
        return UserProductsViewHolder(
            LayoutInflater.from(context).inflate(R.layout.user_product_item, parent,false)
        )
    }

    override fun onBindViewHolder(holder: UserProductsViewHolder, position: Int) {
        holder.userProductNbItems.text = data[position].nbItems.toString()
        holder.userProductName.text = data[position].name.toString()
        Picasso.get().load(data[position].productImage).into(holder.userProductImage)
        holder.userProductPrice.text = "${data[position].price} DZD"


        holder.addToCartBtn.setOnClickListener {
            holder.addToCartBtn.visibility = View.GONE
            holder.progressBar.visibility = View.VISIBLE
            Utils.cartRef.child(Firebase.auth.currentUser!!.uid).child(data[position].productId).setValue(data[position]).addOnCompleteListener { task->
                if(task.isSuccessful){
                    Toast.makeText(context,"Added to cart successfully",Toast.LENGTH_LONG).show()
                    holder.progressBar.visibility = View.GONE
                    holder.addToCartBtn.visibility = View.VISIBLE
                }else {
                    val problemMessage = task.exception!!.message
                    Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                }
            }
        }



        holder.itemView.setOnClickListener {
            val intent = Intent(context,UserProductDetailsActivity::class.java)
            intent.putExtra("productId",data[position].productId)
            context.startActivity(intent)
        }



    }

    override fun getItemCount(): Int {
        return data.size
    }
}