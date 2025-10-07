package dz.gravendev.kadjiecom2.viewHolders

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dz.gravendev.kadjiecom2.R

class ProductViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    val productImage: ImageView = itemView.findViewById(R.id.product_item_image)
    val productName: TextView = itemView.findViewById(R.id.product_item_name)
    val productPrice : TextView = itemView.findViewById(R.id.product_item_price)
    val productNumberOfItems: TextView = itemView.findViewById(R.id.product_item_nb)
    val deleteImage: ImageView = itemView.findViewById(R.id.delete_item_image)
}