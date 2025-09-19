package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast

class RulesFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_rules, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val checkAgree = view.findViewById<CheckBox>(R.id.checkAgree)
        val btnContinue = view.findViewById<Button>(R.id.btnContinue)

        btnContinue.setOnClickListener {
            if (checkAgree.isChecked) {
                Toast.makeText(requireContext(), "Rules accepted!", Toast.LENGTH_SHORT).show()
                // TODO: navigate to next fragment
            } else {
                Toast.makeText(requireContext(), "Please agree to the rules first.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
