package pt.ipbeja.chat.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import pt.ipbeja.chat.databinding.FragmentChatListBinding

// TODO 1 (data): before this screen, create the data layer (see the Todo app):
//  - data/entities: a Contact entity (id, name, ...) and a Message entity (id, contactId, text, sent by me?, time)
//  - data/db: a DAO for each one
//  - data/db: a Room database with a getInstance(context) function

class ChatListFragment : Fragment() {

    private var _binding: FragmentChatListBinding? = null
    private val binding get() = _binding!!

    // TODO 2: get the DAO(s) you need from the database (use "by lazy", like in the Todo app)

    // TODO 3: create the adapter for the list of chats:
    //  - create item_chat.xml (avatar, contact name, last message, ...)
    //  - create a ChatViewHolder and a ChatAdapter
    //  - the adapter receives an onClick lambda, called when the user taps a row

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // TODO 4: configure the RecyclerView (add it to fragment_chat_list.xml first):
        //  - read the chats/contacts from the database and give them to the adapter
        //  - set the adapter on the RecyclerView

        // TODO 5: when a row is tapped, open ChatFragment:
        //  - add ChatFragment to nav_graph.xml, with an action from this fragment
        //  - pass the contact's id as an argument (Safe Args)

        // TODO 6: add a click listener to binding.createContactButton:
        //  - add CreateContactFragment to nav_graph.xml, with an action from this fragment
        //  - navigate to it with findNavController().navigate(...)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
