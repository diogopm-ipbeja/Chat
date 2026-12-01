package pt.ipbeja.chat.ui.contact

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import pt.ipbeja.chat.R
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.data.entities.Contact
import pt.ipbeja.chat.databinding.FragmentCreateContactBinding

class CreateContactFragment : Fragment() {

    private var _binding: FragmentCreateContactBinding? = null
    private val binding get() = _binding!!

    private val contactDao by lazy { ChatDatabase.getInstance(requireContext()).contactDao() }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Connect the toolbar to navigation: shows the back arrow, and tapping it goes back.
        // If this fragment has an android:label in nav_graph.xml, it becomes the toolbar title.
        // PT: Liga a toolbar à navegação: mostra a seta para trás e, ao tocar, volta atrás.
        // Se este fragment tiver um android:label no nav_graph.xml, passa a ser o título da toolbar.
        binding.toolbar.setupWithNavController(findNavController())

        // remove the error as soon as the user starts typing a name
        // PT: remover o erro assim que o utilizador começa a escrever um nome
        binding.nameInput.doAfterTextChanged { binding.nameLayout.error = null }

        binding.saveButton.setOnClickListener { save() }
    }

    private fun save() {
        val name = binding.nameInput.text?.toString()?.trim().orEmpty()
        val phone = binding.phoneInput.text?.toString()?.trim().orEmpty()

        if (name.isEmpty()) {
            binding.nameLayout.error = getString(R.string.error_name_required)
            binding.nameInput.requestFocus()
            return
        }

        contactDao.insert(Contact(name = name, phone = phone.ifEmpty { null }))
        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
