package pt.ipbeja.chat.ui.contact

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.setupWithNavController
import pt.ipbeja.chat.databinding.FragmentCreateContactBinding

class CreateContactFragment : Fragment() {

    private var _binding: FragmentCreateContactBinding? = null
    private val binding get() = _binding!!

    // TODO 1: get the contact DAO from the database (use "by lazy")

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
        binding.toolbar.setupWithNavController(findNavController())

        // TODO 2: add a click listener to the save button
        //  (add the input fields and the button to fragment_create_contact.xml first):
        //  - read the values from the input fields (use trim())
        //  - the name is required: if it's empty, show an error on its TextInputLayout and stop
        //  - insert the new contact in the database
        //  - go back to the list with findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
