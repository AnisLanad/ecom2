package dz.gravendev.kadjiecom2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.admin.AdminHomeActivity
import dz.gravendev.kadjiecom2.databinding.ActivityLoginBinding
import dz.gravendev.kadjiecom2.models.User
import dz.gravendev.kadjiecom2.user.UserHomeActivity

class LoginActivity : AppCompatActivity() {
    lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        auth = Firebase.auth

        binding.signinBtn.setOnClickListener {
           logIn()
        }

        binding.forgotPasswordText.setOnClickListener {
            val intent = Intent(this,ForgotPasswordActivity::class.java)
            startActivity(intent)
        }

        binding.signupText.setOnClickListener {
            val intent = Intent(this,MainActivity::class.java)
            startActivity(intent)
        }




    }

    fun logIn(){
        val email = binding.signinEmail.text.toString()
        val password = binding.signinPassword.text.toString()
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    retrieveUserData()
                    Toast.makeText(this,"LogIn successful",Toast.LENGTH_LONG).show()

                } else {
                    val problemMessage = task.exception!!.message
                    Toast.makeText(this,problemMessage,Toast.LENGTH_LONG).show()
                }
            }
    }

    fun retrieveUserData(){
        val userId = Firebase.auth.currentUser!!.uid
        Utils.userRef.child(userId).addValueEventListener(object :ValueEventListener {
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
        val intent = Intent(this,AdminHomeActivity::class.java)
        startActivity(intent)
    }

    fun goToUserHome(){
        val intent = Intent(this,UserHomeActivity::class.java)
        startActivity(intent)
    }
}