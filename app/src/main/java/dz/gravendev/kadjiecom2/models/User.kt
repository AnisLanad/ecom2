package dz.gravendev.kadjiecom2.models

data class User(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    var isAdmin: Boolean? = false,
)
