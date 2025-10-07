package dz.gravendev.kadjiecom2.viewHolders

import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import dz.gravendev.kadjiecom2.R

class OrdersViewHolder(itemView: View):RecyclerView.ViewHolder(itemView) {
    val fullName: TextView = itemView.findViewById(R.id.order_item_full_name)
    val nbProducts: TextView = itemView.findViewById(R.id.order_item_nb_products)
    val typeOfShipping: TextView = itemView.findViewById(R.id.order_item_type_of_shipping)
    val totalPrice: TextView = itemView.findViewById(R.id.order_item_total_price)
    val orderState: TextView = itemView.findViewById(R.id.order_item_order_state)
    val orderCancelBtn: Button = itemView.findViewById(R.id.order_item_cancel_btn)
    val orderCanceledBtn : Button = itemView.findViewById(R.id.order_item_order_canceled)
    val orderProgressBar : ProgressBar = itemView.findViewById(R.id.order_item_progress_bar)
    val confirmShippingBtn: Button = itemView.findViewById(R.id.order_item_confirm_shipping)
    val adminOrderConfirmBtn : Button = itemView.findViewById(R.id.order_item_confirm_order)
    val adminConfirmShippingBtn : Button = itemView.findViewById(R.id.order_item_shipped)
}