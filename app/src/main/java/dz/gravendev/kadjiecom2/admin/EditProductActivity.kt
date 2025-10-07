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
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.cloudinary.Cloudinary
import com.cloudinary.utils.ObjectUtils
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue
import com.squareup.picasso.Picasso
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.databinding.ActivityEditProductBinding
import dz.gravendev.kadjiecom2.models.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class EditProductActivity : AppCompatActivity() {

    lateinit var productId: String
    lateinit var binding : ActivityEditProductBinding
    lateinit var resultLauncher: ActivityResultLauncher<Intent>
    var imageUri : Uri? = null
    lateinit var product: Product
    lateinit var cloudinary: Cloudinary
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityEditProductBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val config : HashMap<String,String> = HashMap()

        config["cloud_name"]="dnwbuxafs"
        config["api_key"]="356216762432238"
        config["api_secret"]="hHpl4A2WuizbqQXMSSoTjTN5fpA"


        cloudinary = Cloudinary(config)





        productId = intent!!.extras!!.getString("productId").toString()


        retrieveProductFromDb()



        val colors = arrayOf("orange", "yellow", "red", "blue", "brown"," black", "white")

        binding.editProductColor.setOnClickListener {
            val dialog = AlertDialog.Builder(this)

            dialog.setTitle("Select product color")

            dialog.setSingleChoiceItems(colors,-1,
                DialogInterface.OnClickListener { dialogInterface, i ->
                binding.editProductColor.text = colors[i]
                dialogInterface.dismiss()
            })


            dialog.show()
        }

        resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()){ result ->
            if(result.resultCode == RESULT_OK && result.data != null){
                val intent = result.data
                imageUri = intent!!.data!!
                binding.editProductImage.setImageURI(imageUri)
            }

        }

        binding.cancelBtn.setOnClickListener {
            finish()
        }


        binding.editProductImage.setOnClickListener {
            openGallery(resultLauncher)
        }


        binding.editProductBtn.setOnClickListener {
            binding.editProductBtn.visibility = View.GONE
            binding.progressBar.visibility = View.VISIBLE
            updateProductInDb()
        }

    }


    fun retrieveProductFromDb(){
        Utils.productsRef.child(productId).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                product = snapshot.getValue<Product>()!!
                binding.editProductName.setText(product.name.toString())
                binding.editProductColor.text = product.color.toString()
                binding.editProductPrice.setText(product.price.toString())
                binding.editProductDescription.setText(product.description.toString())
                binding.editProductNbItems.setText(product.nbItems.toString())
                Picasso.get().load(product.productImage).into(binding.editProductImage)
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }



    fun openGallery(launcher: ActivityResultLauncher<Intent>) {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE)
            type = "image/*"
        }
        launcher.launch(intent)
    }


    fun updateProductInDb(){
        product.name = binding.editProductName.text.toString()
        product.price = binding.editProductPrice.text.toString().toInt()
        product.description  = binding.editProductDescription.text.toString()
        product.nbItems = binding.editProductNbItems.text.toString().toInt()
        product.color = binding.editProductColor.text.toString()
        Utils.productsRef.child(productId).setValue(product).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                if(imageUri != null){
                    lifecycleScope.launch {
                        val imageUrl = uploadImageToCloudinary()
                        Utils.productsRef.child(productId).child("productImage").setValue(imageUrl).addOnCompleteListener { task ->
                            if(task.isSuccessful) {
                                binding.progressBar.visibility = View.GONE
                                binding.editProductBtn.visibility = View.VISIBLE
                                Toast.makeText(this@EditProductActivity,"Product updated successfully", Toast.LENGTH_LONG).show()
                                finish()
                            }else {
                                val problemMessage = task.exception!!.message
                                Toast.makeText(this@EditProductActivity,problemMessage,Toast.LENGTH_LONG).show()
                            }
                        }

                    }

                }else{
                    Toast.makeText(this@EditProductActivity,"Product updated successfully", Toast.LENGTH_LONG).show()
                    finish()
                }

            }else {
                val problemMessage = task.exception!!.message
                Toast.makeText(this@EditProductActivity,problemMessage,Toast.LENGTH_LONG).show()
            }
        }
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
        val file = uriToFile(this,imageUri!!)
        return withContext(Dispatchers.IO){
            try {
                val options = ObjectUtils.asMap(
                    "folder","productsImages",
                    "public_id", productId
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

}