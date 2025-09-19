package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import android.widget.AdapterView
import android.widget.Button
import android.widget.Spinner
import com.google.android.material.switchmaterial.SwitchMaterial




class SettingsFragment : Fragment() {
    // TODO: Rename and change types of parameters
    class SettingsFragment : Fragment() {

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            return inflater.inflate(R.layout.fragment_settings, container, false)
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            val switchNotifications = view.findViewById<SwitchMaterial>(R.id.switchNotifications)
            val spinnerLanguage = view.findViewById<Spinner>(R.id.spinnerLanguage)
            val btnLogout = view.findViewById<Button>(R.id.btnLogout)

            // Example: Toggle notifications
            switchNotifications.setOnCheckedChangeListener { _, isChecked ->
                Toast.makeText(requireContext(), "Notifications: $isChecked", Toast.LENGTH_SHORT)
                    .show()
            }

            // Spinner selection
            spinnerLanguage.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val language = parent.getItemAtPosition(position).toString()
                    Toast.makeText(requireContext(), "Selected: $language", Toast.LENGTH_SHORT)
                        .show()
                }

                override fun onNothingSelected(parent: AdapterView<*>) {}
            }

            // Logout
            btnLogout.setOnClickListener {
                Toast.makeText(requireContext(), "Logging out...", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
