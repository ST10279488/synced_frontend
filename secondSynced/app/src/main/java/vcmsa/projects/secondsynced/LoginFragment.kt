package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast


class LoginFragment : Fragment() {
    // TODO: Rename and change types of parameters
    class LoginFragment : Fragment() {

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            return inflater.inflate(R.layout.fragment_login, container, false)
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            val btnLogin = view.findViewById<Button>(R.id.btnLogin)
            val btnRegister = view.findViewById<Button>(R.id.btnRegister)
            val btnGoogle = view.findViewById<Button>(R.id.btnGoogle)
            val btnFacebook = view.findViewById<Button>(R.id.btnFacebook)

            btnLogin.setOnClickListener {
                Toast.makeText(requireContext(), "Login clicked", Toast.LENGTH_SHORT).show()
            }
            btnRegister.setOnClickListener {
                Toast.makeText(requireContext(), "Register clicked", Toast.LENGTH_SHORT).show()
            }
            btnGoogle.setOnClickListener {
                Toast.makeText(requireContext(), "Google login clicked", Toast.LENGTH_SHORT).show()
            }
            btnFacebook.setOnClickListener {
                Toast.makeText(requireContext(), "Facebook login clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

}
