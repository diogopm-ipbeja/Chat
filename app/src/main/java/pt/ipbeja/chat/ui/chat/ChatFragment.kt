package pt.ipbeja.chat.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.navigation.ui.setupWithNavController
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.data.entities.Message
import pt.ipbeja.chat.databinding.FragmentChatBinding
import kotlin.random.Random

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private val args by navArgs<ChatFragmentArgs>()

    private val contactDao by lazy { ChatDatabase.getInstance(requireContext()).contactDao() }
    private val messageDao by lazy { ChatDatabase.getInstance(requireContext()).messageDao() }

    private val adapter = MessageAdapter(mutableListOf())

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
        // PT: Liga a toolbar à navegação: mostra a seta para trás e, ao tocar, volta atrás.
        // Não dar a este fragment um android:label no nav_graph.xml: o label passaria
        // a ser o título da toolbar, por cima do nome do contacto.
        binding.toolbar.setupWithNavController(findNavController())

        val contact = contactDao.getById(args.contactId)
        binding.contactName.text = contact.name

        // Fill the adapter BEFORE attaching it: the RecyclerView reads the data when it
        // first draws, so no notify is needed.
        // PT: Preencher o adapter ANTES de o ligar: a RecyclerView lê os dados quando
        // desenha pela primeira vez, por isso não é preciso notify.
        adapter.setMessages(messageDao.getByContact(args.contactId))
        binding.messagesRecyclerView.adapter = adapter

        binding.sendButton.setOnClickListener { sendMessage() }
    }

    private fun sendMessage() {
        val text = binding.messageInput.text?.toString()?.trim().orEmpty()
        if (text.isEmpty()) return

        binding.messageInput.text?.clear()


        val sentByMe = Random.nextBoolean()

        val message = Message(contactId = args.contactId, text = text, sentByMe = sentByMe)
        val id = messageDao.insert(message)

        val updatedMessage = message.copy(id = id)

        adapter.addMessage(updatedMessage)
        binding.messagesRecyclerView.scrollToPosition(adapter.itemCount - 1)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
