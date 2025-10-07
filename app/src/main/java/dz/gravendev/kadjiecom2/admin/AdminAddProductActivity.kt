package dz.gravendev.kadjiecom2.admin

import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.transition.Visibility
import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import com.google.firebase.Firebase
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.database
import dz.gravendev.kadjiecom2.databinding.ActivityAdminAddProductBinding
import dz.gravendev.kadjiecom2.models.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class AdminAddProductActivity : AppCompatActivity() {
    lateinit var binding: ActivityAdminAddProductBinding
    lateinit var resultLauncher: ActivityResultLauncher<Intent>
    lateinit var cloudinary: Cloudinary
    lateinit var imageUri: Uri
    lateinit var productRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAdminAddProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val config : HashMap<String,String> = HashMap()

        config["cloud_name"]="dnwbuxafs"
        config["api_key"]="356216762432238"
        config["api_secret"]="hHpl4A2WuizbqQXMSSoTjTN5fpA"


        cloudinary = Cloudinary(config)




        resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){result ->
            if(result.resultCode == RESULT_OK && result.data != null){
                val intent = result.data
                imageUri = intent!!.data!!
                binding.addProductImage.setImageURI(imageUri)
            }

        }


        val colors = arrayOf("orange", "yellow", "red", "blue", "brown"," black", "white")

        binding.addProductColor.setOnClickListener {
            val dialog = AlertDialog.Builder(this)

            dialog.setTitle("Select product color")

            dialog.setSingleChoiceItems(colors,-1,DialogInterface.OnClickListener { dialogInterface, i ->
                binding.addProductColor.text = colors[i]
                dialogInterface.dismiss()
            })


            dialog.show()
        }






        binding.addProductBtn.setOnClickListener {
            binding.addProductBtn.visibility = View.GONE
            binding.progressBar.visibility = View.VISIBLE
            addProduct()
        }

        binding.addProductImage.setOnClickListener {
            openGallery(resultLauncher)

        }


    }

    fun openGallery(launcher: ActivityResultLauncher<Intent>) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "image/*"
        }
        launcher.launch(intent)
    }


    fun uriToFile(context: Context, uri: Uri): File {
        val inputStream = context.contentResolver.openInputStream(uri)
        val tempFile = File.createTempFile("upload","*",context.cacheDir)
        tempFile.outputStream().use{
            inputStream?.copyTo(it)
        }
        return tempFile
    }



    suspend fun uploadImageToCloudinary(): String{
        val file = uriToFile(this,imageUri)
        return withContext(Dispatchers.IO){
            try {
                val options = ObjectUtils.asMap(
                    "folder","productsImages",
                    "public_id", productRef.key.toString()
                )
                val result = cloudinary.uploader().upload(file,options)
                val imageUrl = result["secure_url"] as? String
                file.delete()
                imageUrl ?: throw Exception("image nas pas eté uploader avec succé")
            }catch (e: Exception){
                e.printStackTrace()
            }
        }.toString()

    }


    fun addProduct() {
        productRef = Firebase.database.getReference("Products").push()

        val productId = productRef.key
        val product = Product(
            binding.addProductName.text.toString(),
            binding.addProductPrice.text.toString().toInt(),
            binding.addProductColor.text.toString(),
            binding.addProductNbItems.text.toString().toInt(),
            "",
            binding.addProductDescription.text.toString(),
            productId!!)

        productRef.setValue(product).addOnCompleteListener {task ->
            if(task.isSuccessful){
                lifecycleScope.launch {
                    try {
                        val imageUrl = uploadImageToCloudinary()
                        productRef.child("productImage").setValue(imageUrl).addOnCompleteListener { task ->
                            if(task.isSuccessful){
                                Toast.makeText(this@AdminAddProductActivity,"product added successfully",Toast.LENGTH_LONG).show()
                                binding.addProductBtn.visibility = View.VISIBLE
                                binding.progressBar.visibility = View.GONE
                                finish()
                            }else {
                                val problemMessage = task.exception!!.message
                                Toast.makeText(this@AdminAddProductActivity,problemMessage,Toast.LENGTH_LONG).show()
                            }
                        }
                    }catch (e:Exception){
                        e.printStackTrace()
                    }
                }
            }else{
                val problemMessage = task.exception!!.message
                Toast.makeText(this,problemMessage,Toast.LENGTH_LONG).show()
            }
        }
    }
}