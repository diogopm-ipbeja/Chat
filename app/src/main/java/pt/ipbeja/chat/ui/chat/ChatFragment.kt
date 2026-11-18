package pt.ipbeja.chat.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import pt.ipbeja.chat.databinding.FragmentChatBinding

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    // TODO 1: read the contact's id passed by ChatListFragment
    //  - add an <argument> to this fragment in nav_graph.xml
    //  - use "by navArgs<ChatFragmentArgs>()"

    // TODO 2: get the DAO(s) you need from the database (use "by lazy")

    // TODO 3: create the adapter for the messages:
    //  - create two item layouts: one for messages I sent, one for messages I received
    //    (colors: @color/chat_bubble_sent and @color/chat_bubble_received)
    //  - create a MessageAdapter that uses a different view type for each kind of message

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Connect the toolbar to navigation: shows the back arrow, and tapping it goes back.
        // Don't give this fragment an android:label in nav_graph.xml: the label would
        // become the toolbar title, on top of the contact's name below.
        binding.toolbar.setupWithNavController(findNavController())

        // TODO 4: fetch the contact from the database (using the id from TODO 1)
        //  and fill the toolbar: binding.contactName, binding.contactSubtitle, binding.avatarImage

        // TODO 5: configure the RecyclerView (add it to fragment_chat.xml first):
        //  - read this contact's messages from the database and give them to the adapter
        //  - scroll to the last message

        // TODO 6: send a message (add the input field and send button to fragment_chat.xml first):
        //  - ignore empty messages
        //  - save the message in the database
        //  - clear the input field and refresh the list
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
