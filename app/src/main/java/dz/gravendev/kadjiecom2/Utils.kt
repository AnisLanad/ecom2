package dz.gravendev.kadjiecom2

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.database
import dz.gravendev.kadjiecom2.models.User

object Utils {

    val database = Firebase.database
    val productsRef = database.getReference("Products")
    val cartRef = database.getReference("Cart")
    val ordersRef = database.getReference("Orders")
    val userRef = database.getReference("Users")


    var user: User? = null

}