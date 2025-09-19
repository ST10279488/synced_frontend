package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast


class HomeFragment : Fragment() {
    // TODO: Rename and change types of parameters


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home2, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnSync = view.findViewById<Button>(R.id.btnSync)
        val btnAllow = view.findViewById<Button>(R.id.btnAllow)
        val btnNotNow = view.findViewById<Button>(R.id.btnNotNow)

        btnSync.setOnClickListener {
            Toast.makeText(requireContext(), "Syncing...", Toast.LENGTH_SHORT).show()
        }

        btnAllow.setOnClickListener {
            Toast.makeText(requireContext(), "Notifications allowed!", Toast.LENGTH_SHORT).show()
        }

        btnNotNow.setOnClickListener {
            Toast.makeText(requireContext(), "Maybe later!", Toast.LENGTH_SHORT).show()
        }
    }
}