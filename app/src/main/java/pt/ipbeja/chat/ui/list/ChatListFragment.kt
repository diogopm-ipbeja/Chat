package pt.ipbeja.chat.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.databinding.FragmentChatListBinding

class ChatListFragment : Fragment() {

    private var _binding: FragmentChatListBinding? = null
    private val binding get() = _binding!!

    private val contactDao by lazy { ChatDatabase.getInstance(requireContext()).contactDao() }

    private val adapter = ChatAdapter { contact ->
        findNavController().navigate(
            ChatListFragmentDirections.actionChatListFragmentToChatFragment(contact.id)
        )
    }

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

        binding.chatsRecyclerView.adapter = adapter

        // the view is created again when coming back from the other screens,
        // so this also picks up new contacts
        // PT: a view é criada outra vez ao voltar dos outros ecrãs,
        // por isso isto também apanha contactos novos
        adapter.setData(contactDao.getAll())

        binding.createContactButton.setOnClickListener {
            findNavController().navigate(
                ChatListFragmentDirections.actionChatListFragmentToCreateContactFragment()
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
