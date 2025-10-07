package dz.gravendev.kadjiecom2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import dz.gravendev.kadjiecom2.databinding.ActivityForgotPasswordBinding

class ForgotPasswordActivity : AppCompatActivity() {
    lateinit var binding : ActivityForgotPasswordBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)

        setContentView(binding.root)





        binding.sendConfirmationEmail.setOnClickListener {
            sendEmailVerification()
        }

    }




    fun goToLogIn(){
        val intent = Intent(this,LoginActivity::class.java)
        startActivity(intent)
    }


    fun sendEmailVerification() {
        val auth = Firebase.auth
        auth.sendPasswordResetEmail(binding.forgotPasswordEmail.text.toString())
            .addOnCompleteListener { task ->
                if(task.isSuccessful){
                    Toast.makeText(this,"email sent successfully",Toast.LENGTH_LONG).show()
                    goToLogIn()
                }else {
                    val problemMessage = task.exception!!.message
                    Toast.makeText(this,problemMessage,Toast.LENGTH_LONG).show()
                }
            }
    }
}