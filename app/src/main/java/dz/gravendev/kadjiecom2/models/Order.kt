package dz.gravendev.kadjiecom2.models

import dz.gravendev.kadjiecom2.enume.OrderStats

data class Order(
    val fullName: String = "",
    val phoneNumber: String = "",
    val wilaya: String = "",
    val address: String = "",
    val typeOfShipping: String = "",
    val comment: String = "",
    val products : ArrayList<Product> = ArrayList<Product>(),
    val orderId : String = "",
    val totalPrice : String = "",
    val state: OrderStats = OrderStats.Waiting,
    val userId: String = ""
)
