package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.GridLayout


class RegisterFragment : Fragment() {
    // TODO: Rename and change types of parameters
    class ResgisterFragment : Fragment() {
        private lateinit var etEmail: EditText
        private lateinit var etPassword: EditText
        private lateinit var etConfirmPassword: EditText
        private lateinit var etName: EditText
        private lateinit var btnRegister: Button
        private lateinit var avatarGrid: GridLayout

        private var selectedAvatar: Int? = null  // store selected avatar id

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            val view = inflater.inflate(R.layout.fragment_register, container, false)

            // Initialize UI components
            etEmail = view.findViewById(R.id.etEmail)
            etPassword = view.findViewById(R.id.etPassword)
            etConfirmPassword = view.findViewById(R.id.etConfirmPassword)
            etName = view.findViewById(R.id.etName)
            btnRegister = view.findViewById(R.id.btnRegister)
            avatarGrid = view.findViewById(R.id.avatarGrid)

            setupAvatarSelection(view)

            btnRegister.setOnClickListener {
                registerUser()
            }

            return view
        }

        private fun setupAvatarSelection(view: View) {
            val avatarIds = listOf(
                R.id.avatar1, R.id.avatar2, R.id.avatar3, R.id.avatar4,
                R.id.avatar5, R.id.avatar6, R.id.avatar7, R.id.avatar8
            )

            for (id in avatarIds) {
                val avatarButton = view.findViewById<ImageButton>(id)
                avatarButton.setOnClickListener {
                    clearAvatarSelection(view, avatarIds)
                    avatarButton.setBackgroundResource(R.drawable.avatar_bg) // highlight
                    selectedAvatar = id
                }
            }
        }

        private fun clearAvatarSelection(view: View, avatarIds: List<Int>) {
            for (id in avatarIds) {
                val avatarButton = view.findViewById<ImageButton>(id)
                avatarButton.setBackgroundResource(R.drawable.avatar_bg) // reset
            }
        }

        private fun registerUser() {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()
            val name = etName.text.toString().trim()

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || name.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return
            }

            if (password != confirmPassword) {
                Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
                return
            }

            if (selectedAvatar == null) {
                Toast.makeText(requireContext(), "Please choose an avatar", Toast.LENGTH_SHORT).show()
                return
            }

            // For now, just show success
            Toast.makeText(requireContext(), "Registered: $name", Toast.LENGTH_LONG).show()

            // TODO: Save data to database / API
        }
    }
}
