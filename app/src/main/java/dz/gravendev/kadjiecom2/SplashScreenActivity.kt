package dz.gravendev.kadjiecom2

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.admin.AdminHomeActivity
import dz.gravendev.kadjiecom2.databinding.ActivitySplashScreenBinding
import dz.gravendev.kadjiecom2.models.User
import dz.gravendev.kadjiecom2.user.UserHomeActivity

class SplashScreenActivity : AppCompatActivity() {
    lateinit var binding: ActivitySplashScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }


    public override fun onStart() {
        super.onStart()
        // Check if user is signed in (non-null) and update UI accordingly.
        val currentUser = Firebase.auth.currentUser
        if (currentUser != null) {
            retrieveUserData()
        }else {
            goToLogIn()
        }
    }


    fun retrieveUserData(){
        val userId = Firebase.auth.currentUser!!.uid
        Utils.userRef.child(userId).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                Utils.user = snapshot.getValue<User>()

                if(Utils.user != null){
                    val user = Utils.user!!
                    if(user.isAdmin == true){
                        goToAdminHome()
                    }else {
                        goToUserHome()

                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }


    fun goToAdminHome(){
        val intent = Intent(this, AdminHomeActivity::class.java)
        startActivity(intent)
    }

    fun goToUserHome(){
        val intent = Intent(this, UserHomeActivity::class.java)
        startActivity(intent)
    }

    fun goToLogIn(){
        val intent = Intent(this,LoginActivity::class.java)
        startActivity(intent)
    }
}