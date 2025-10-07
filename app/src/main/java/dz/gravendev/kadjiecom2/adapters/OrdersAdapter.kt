package dz.gravendev.kadjiecom2.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.enume.OrderStats
import dz.gravendev.kadjiecom2.models.Order
import dz.gravendev.kadjiecom2.viewHolders.OrdersViewHolder

class OrdersAdapter(
    val context: Context,
    val data: ArrayList<Order>
):RecyclerView.Adapter<OrdersViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrdersViewHolder {
        return OrdersViewHolder(
            LayoutInflater.from(context).inflate(R.layout.order_item, parent,false)
        )
    }

    override fun onBindViewHolder(holder: OrdersViewHolder, position: Int) {

        selectButtonState(data[position].state,holder)
        holder.fullName.text = data[position].fullName
        holder.orderState.text = "State: ${data[position].state}"
        holder.nbProducts.text = "${data[position].products.size} Products"
        holder.totalPrice.text = "${data[position].totalPrice} DZD"
        holder.typeOfShipping.text = data[position].typeOfShipping

        holder.orderCancelBtn.setOnClickListener {

            val dialog = AlertDialog.Builder(context)
            dialog.setTitle("Cancel order")
            dialog.setMessage("Are you sure you want to cancel this order ?")
            dialog.setPositiveButton("Yes"){dialog, _ ->
                holder.orderCancelBtn.visibility = View.GONE
                holder.orderProgressBar.visibility = View.VISIBLE
                Utils.ordersRef.child(data[position].orderId).removeValue().addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        Toast.makeText(context,"Order canceled successfully",Toast.LENGTH_LONG).show()
                        holder.orderProgressBar.visibility = View.GONE
                        holder.orderCanceledBtn.visibility = View.VISIBLE
                    }else {
                        val problemMessage = task.exception!!.message
                        Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                    }
                }
            }
            dialog.setNegativeButton("No"){dialog,_ ->
                dialog.dismiss()
            }
            dialog.show()

        }


        holder.confirmShippingBtn.setOnClickListener {
            holder.orderProgressBar.visibility = View.VISIBLE
            holder.confirmShippingBtn.visibility = View.GONE
            Utils.ordersRef.child(data[position].orderId).child("state").setValue("Delivered").addOnCompleteListener { task ->
                if(task.isSuccessful){
                    holder.orderState.text = "State: Delivered"
                    holder.orderProgressBar.visibility = View.GONE
                    Toast.makeText(context,"Order state changed successfully",Toast.LENGTH_LONG).show()
                }else {
                    val problemMessage = task.exception!!.message
                    Toast.makeText(context,problemMessage,Toast.LENGTH_LONG).show()
                    holder.orderProgressBar.visibility = View.GONE
                    holder.confirmShippingBtn.visibility = View.VISIBLE
                }

            }
        }

    }

    override fun getItemCount(): Int {
        return data.size
    }


    fun selectButtonState(state: OrderStats,holder: OrdersViewHolder){
        when(state){
            OrderStats.Waiting -> {
                holder.orderCancelBtn.visibility = View.VISIBLE
                holder.confirmShippingBtn.visibility = View.GONE
            }

            OrderStats.Shipped -> {
                holder.confirmShippingBtn.visibility = View.VISIBLE
                holder.orderCancelBtn.visibility = View.GONE
            }
            else-> {
                holder.confirmShippingBtn.visibility = View.GONE
                holder.orderCancelBtn.visibility = View.GONE
            }

        }

    }
}