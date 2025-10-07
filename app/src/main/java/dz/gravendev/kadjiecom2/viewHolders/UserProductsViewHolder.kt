package dz.gravendev.kadjiecom2.viewHolders

import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dz.gravendev.kadjiecom2.R

class UserProductsViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    val userProductImage : ImageView = itemView.findViewById(R.id.user_product_item_image)
    val userProductName: TextView = itemView.findViewById(R.id.user_product_item_name)
    val userProductPrice: TextView = itemView.findViewById(R.id.user_product_item_price)
    val userProductNbItems: TextView = itemView.findViewById(R.id.user_product_item_nb)
    val addToCartBtn: Button = itemView.findViewById(R.id.user_product_item_btn)
    val progressBar : ProgressBar = itemView.findViewById(R.id.progress_bar_user_cart)
}