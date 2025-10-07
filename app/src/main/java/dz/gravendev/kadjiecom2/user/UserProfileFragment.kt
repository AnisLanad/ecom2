package dz.gravendev.kadjiecom2.user

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import dz.gravendev.kadjiecom2.LoginActivity
import dz.gravendev.kadjiecom2.R
import dz.gravendev.kadjiecom2.Utils
import dz.gravendev.kadjiecom2.databinding.FragmentUserProfileBinding


class UserProfileFragment : Fragment() {
   lateinit var binding : FragmentUserProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentUserProfileBinding.inflate(layoutInflater)

        binding.name.text = Utils.user!!.name
        binding.email.text = Utils.user!!.email
        binding.phone.text = Utils.user!!.phone


        binding.logout.setOnClickListener {
            Firebase.auth.signOut()

            val intent = Intent(requireContext(),LoginActivity::class.java)
            startActivity(intent)
            activity?.finish()

        }

        return binding.root
    }


}