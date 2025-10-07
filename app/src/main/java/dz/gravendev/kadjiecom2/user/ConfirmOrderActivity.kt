package dz.gravendev.kadjiecom2.user

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.databinding.ActivityConfirmOrderBinding
import dz.gravendev.kadjiecom2.enume.OrderStats
import dz.gravendev.kadjiecom2.models.Order

class ConfirmOrderActivity : AppCompatActivity() {
    lateinit var binding: ActivityConfirmOrderBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityConfirmOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.confirmOrderFullName.setText(Utils.user!!.name)
        binding.confirmOrderPhoneNumber.setText(Utils.user!!.phone)


        val wilaya = arrayOf("adrar","chlef","laghouat","batna","alger","tiziouzou","bejaia","oran","blida","biskra","bechar")
        binding.confirmOrderWilaya.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Select your wilaya")

            dialog.setSingleChoiceItems(wilaya,-1,DialogInterface.OnClickListener{dialogInterface, i ->
                binding.confirmOrderWilaya.text = wilaya[i]
                dialogInterface.dismiss()
            })
            dialog.show()
        }

        val shippingTypes = arrayOf("bureau","a domicile")

        binding.confirmOrderTypeOfShipping.setOnClickListener {
            val dialog = AlertDialog.Builder(this)
            dialog.setTitle("Select the type of shipping")

            dialog.setSingleChoiceItems(shippingTypes,-1,DialogInterface.OnClickListener{dialogInterface, i ->
                binding.confirmOrderTypeOfShipping.text = shippingTypes[i]
                dialogInterface.dismiss()
            })
            dialog.show()
        }


        binding.confirmOrderBtn.setOnClickListener {
            confirmOrder()
        }

    }


    fun confirmOrder(){
        val orderRef = Utils.ordersRef.push()
        val orderId = orderRef.key
        val order = Order(
            binding.confirmOrderFullName.text.toString(),
            binding.confirmOrderPhoneNumber.text.toString(),
            binding.confirmOrderWilaya.text.toString(),
            binding.confirmOrderFullAddress.text.toString(),
            binding.confirmOrderTypeOfShipping.text.toString(),
            binding.confirmOrderComment.text.toString(),
            UserCartFragment.products,
            orderId!!,
            UserCartFragment.totalPrice.toString(),
            OrderStats.Waiting,
            Firebase.auth.currentUser!!.uid

        )
        orderRef.setValue(order).addOnCompleteListener { task ->
            if(task.isSuccessful){
                Utils.cartRef.child(Firebase.auth.currentUser!!.uid).removeValue().addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        val dialog = AlertDialog.Builder(this)
                        dialog.setTitle("Order received")
                        dialog.setMessage("Thanks for your trust !, we will back to you soon")
                        dialog.setPositiveButton("OK", DialogInterface.OnClickListener { dialogInterface, i ->

                            val intent = Intent(this@ConfirmOrderActivity, UserHomeActivity::class.java)
                            startActivity(intent)
                            finish()
                        })
                        dialog.show()
                    }
                }
            }
        }


    }
}