package dz.gravendev.kadjiecom2.user

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.databinding.ActivityUserHomeBinding

class UserHomeActivity : AppCompatActivity() {
    lateinit var binding : ActivityUserHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityUserHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fragments = ArrayList<Fragment>()
        fragments.add(UserHomeFragment())
        fragments.add(UserCartFragment())
        fragments.add(UserOrdersFragment())
        fragments.add(UserProfileFragment())

        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragments[0]).commit()

        binding.icnHome.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragments[0]).commit()
        }

        binding.icnCart.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragments[1]).commit()
        }


        binding.icnOrders.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragments[2]).commit()
        }

        binding.icnProfile.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragments[3]).commit()
        }
    }
}