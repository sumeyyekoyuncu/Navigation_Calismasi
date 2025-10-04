package sumeyye.koyuncu.odev4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import sumeyye.koyuncu.odev4.databinding.ActivityMainBinding
import sumeyye.koyuncu.odev4.databinding.FragmentAnasayfaBinding

class AnasayfaFragment : Fragment() {
    private lateinit var binding: FragmentAnasayfaBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
     binding=FragmentAnasayfaBinding.inflate(inflater, container, false)
        binding.buttonAyaGit.setOnClickListener {
           Navigation.findNavController(it).navigate(R.id.AnasayfadanAyaGecis)
        }
        binding.ButtonXeGit.setOnClickListener {
            Navigation.findNavController(it).navigate(R.id.AnasayfadanXeGecis)
        }
        return binding.root
    }

}