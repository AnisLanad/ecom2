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
import com.google.firebase.database.database
import com.google.firebase.database.getValue
import dz.gravendev.kadjiecom2.admin.AdminHomeActivity
import dz.gravendev.kadjiecom2.databinding.ActivityMainBinding
import dz.gravendev.kadjiecom2.models.User
import dz.gravendev.kadjiecom2.user.UserHomeActivity

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = Firebase.auth





        binding.signupBtn.setOnClickListener {
            val email = binding.signupEmail.text.toString()
            val password = binding.signupPassword.text.toString()
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        saveUserData()
                        Toast.makeText(this,"Account created successfully",Toast.LENGTH_LONG).show()

                    } else {
                        val problemMessage = task.exception!!.message
                        Toast.makeText(this,problemMessage,Toast.LENGTH_LONG).show()
                    }
                }
        }


        binding.loginText.setOnClickListener {
            val intent = Intent(this,LoginActivity::class.java)
            startActivity(intent)
        }



    }







    fun saveUserData(){
        val database = Firebase.database
        val userId = auth.currentUser!!.uid
        val myRef = database.getReference("Users").child(userId)
        val user = User(binding.signupFullName.text.toString(),binding.signupEmail.text.toString(),binding.signupPhoneNumber.text.toString())
        myRef.setValue(user).addOnCompleteListener { task ->
            if(task.isSuccessful){
                goToLogIn()

            }else{
                val problemMessage = task.exception!!.message
                Toast.makeText(this,problemMessage,Toast.LENGTH_LONG).show()
            }
        }

    }

    fun goToLogIn(){
        val intent = Intent(this,LoginActivity::class.java)
        startActivity(intent)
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