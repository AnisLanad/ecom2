package dz.gravendev.kadjiecom2.adapters

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.admin.EditProductActivity
import dz.gravendev.kadjiecom2.models.Product
import dz.gravendev.kadjiecom2.viewHolders.ProductViewHolder

class ProductAdapter(
    val context: Context,
    val data: ArrayList<Product>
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
            val dialog = AlertDialog.Builder(context)
            dialog.setTitle("Delete confirmation")
            dialog.setMessage("Are you sure you want to delete this product now ?")
            dialog.setPositiveButton("yes",DialogInterface.OnClickListener { dialogInterface, i ->
                Utils.productsRef.child(data[position].productId).removeValue()
                    .addOnCompleteListener { task ->
                        if(task.isSuccessful){
                            Toast.makeText(context,"Product deleted successfully", Toast.LENGTH_LONG).show()
                            dialogInterface.dismiss()
                        }else {
                            val problemMessage = task.exception!!.message
                            Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                            dialogInterface.dismiss()
                        }
                    }
            })

            dialog.setNegativeButton("no",DialogInterface.OnClickListener { dialogInterface, i ->
                dialogInterface.dismiss()
            })

            dialog.show()
        }


        holder.itemView.setOnClickListener {
            val intent = Intent(context,EditProductActivity::class.java)
            intent.putExtra("productId",data[position].productId)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return data.size
    }
}