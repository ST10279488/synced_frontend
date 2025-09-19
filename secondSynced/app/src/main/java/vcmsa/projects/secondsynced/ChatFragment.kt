package vcmsa.projects.secondsynced

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class ChatFragment : Fragment() {
    // TODO: Rename and change types of parameters
    class ChatFragment : Fragment() {

        private lateinit var recyclerView: RecyclerView
        private lateinit var adapter: ChatAdapter

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            val view = inflater.inflate(R.layout.fragment_chat, container, false)
            recyclerView = view.findViewById(R.id.chatRecyclerView)

            val messages = listOf(
                ChatMessage("Hey! I saw we both love comedy movies! 😍", true),
                ChatMessage("Yes! What's your favorite comedy?", false),
                ChatMessage("I love The Office! Want to play a game? 🎮", true)
            )

            adapter = ChatAdapter(messages)
            recyclerView.layoutManager = LinearLayoutManager(requireContext())
            recyclerView.adapter = adapter

            return view
        }
    }
}