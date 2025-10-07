package dz.gravendev.kadjiecom2.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.admin.AdminOrderDetails
import dz.gravendev.kadjiecom2.enume.OrderStats
import dz.gravendev.kadjiecom2.models.Order
import dz.gravendev.kadjiecom2.viewHolders.OrdersViewHolder

class AdminOrdersAdapter(
    val context: Context,
    val data: ArrayList<Order>
):RecyclerView.Adapter<OrdersViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrdersViewHolder {
        return OrdersViewHolder(
            LayoutInflater.from(context).inflate(R.layout.order_item, parent,false)
        )
    }

    override fun onBindViewHolder(holder: OrdersViewHolder, position: Int) {
        selectButtonStat(data[position].state,holder)
        holder.fullName.text = data[position].fullName
        holder.orderState.text = "State: ${data[position].state}"
        holder.nbProducts.text = "${data[position].products.size} Products"
        holder.totalPrice.text = "${data[position].totalPrice} DZD"
        holder.typeOfShipping.text = data[position].typeOfShipping


        holder.itemView.setOnClickListener {
            val intent = Intent(context, AdminOrderDetails::class.java)
            intent.putExtra("orderId",data[position].orderId)
            context.startActivity(intent)
        }

        holder.adminOrderConfirmBtn.setOnClickListener {
            holder.adminOrderConfirmBtn.visibility = View.GONE
            holder.orderProgressBar.visibility = View.VISIBLE
            Utils.ordersRef.child(data[position].orderId).child("state")
                .setValue("Confirmed").addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        holder.orderProgressBar.visibility = View.GONE
                        holder.adminConfirmShippingBtn.visibility = View.VISIBLE
                        holder.orderState.text = "State: Confirmed"
                        Toast.makeText(context,"Order state changed to confirmed successfully",Toast.LENGTH_LONG).show()

                    }else {
                        val problemMessage = task.exception!!.message
                        holder.adminOrderConfirmBtn.visibility = View.VISIBLE
                        holder.orderProgressBar.visibility = View.GONE
                        Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                    }
                }
        }

        holder.adminConfirmShippingBtn.setOnClickListener {
            holder.adminConfirmShippingBtn.visibility = View.GONE
            holder.orderProgressBar.visibility = View.VISIBLE
            Utils.ordersRef.child(data[position].orderId).child("state").setValue("Shipped").addOnCompleteListener { task ->
                if(task.isSuccessful){
                    holder.orderState.text = "State: Shipped"
                    Toast.makeText(context,"Order state changed to Shipped successfully",Toast.LENGTH_LONG).show()
                    holder.orderProgressBar.visibility = View.GONE
                }else {
                    holder.orderProgressBar.visibility = View.GONE
                    holder.adminConfirmShippingBtn.visibility = View.VISIBLE
                    val problemMessage = task.exception!!.message
                    Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                }
            }
        }



    }

    override fun getItemCount(): Int {
        return data.size
    }


    fun selectButtonStat(state: OrderStats, holder: OrdersViewHolder){
        when(state){
            OrderStats.Waiting -> {
                holder.adminOrderConfirmBtn.visibility = View.VISIBLE
                holder.orderCancelBtn.visibility = View.GONE
                holder.confirmShippingBtn.visibility = View.GONE
                holder.adminConfirmShippingBtn.visibility = View.GONE
            }

            OrderStats.Confirmed -> {
                holder.adminOrderConfirmBtn.visibility = View.GONE
                holder.orderCancelBtn.visibility = View.GONE
                holder.confirmShippingBtn.visibility = View.GONE
                holder.adminConfirmShippingBtn.visibility = View.VISIBLE
            }
            else -> {
                holder.adminOrderConfirmBtn.visibility = View.GONE
                holder.orderCancelBtn.visibility = View.GONE
                holder.confirmShippingBtn.visibility = View.GONE
                holder.adminConfirmShippingBtn.visibility = View.GONE

            }
        }
    }
}