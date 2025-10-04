package sumeyye.koyuncu.odev4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import sumeyye.koyuncu.odev4.databinding.FragmentBBinding

class BFragment : Fragment() {
    private lateinit var binding: FragmentBBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
       binding=FragmentBBinding.inflate(inflater, container, false)
        binding.buttonYyeGit.setOnClickListener {
            Navigation.findNavController(it).navigate(R.id.BdenYyeGit)
        }
        return binding.root
    }

    }
