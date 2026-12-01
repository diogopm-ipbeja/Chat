package pt.ipbeja.chat.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import pt.ipbeja.chat.databinding.FragmentChatBinding

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ChatViewModel by viewModels()

    private val adapter = MessageAdapter()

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

        binding.messagesRecyclerView.adapter = adapter

        binding.contactName.text = viewModel.contact.name

        // The ViewModel already has the messages: after a rotation they are not loaded again.
        // PT: O ViewModel já tem as mensagens: depois de uma rotação não são carregadas outra vez.
        adapter.setMessages(viewModel.messages)
        binding.messagesRecyclerView.scrollToPosition(adapter.itemCount - 1)

        binding.sendButton.setOnClickListener { sendMessage() }
    }

    private fun sendMessage() {
        val message = viewModel.sendMessage(binding.messageInput.text?.toString().orEmpty())
            ?: return

        binding.messageInput.text?.clear()

        // Nothing tells the screen the data changed, so we add the new message ourselves.
        // PT: Nada avisa o ecrã de que os dados mudaram, por isso adicionamos nós a mensagem nova.
        adapter.addMessage(message)
        binding.messagesRecyclerView.scrollToPosition(adapter.itemCount - 1)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
