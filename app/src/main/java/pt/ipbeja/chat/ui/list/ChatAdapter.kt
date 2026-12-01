package pt.ipbeja.chat.ui.list

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import pt.ipbeja.chat.data.entities.Contact
import pt.ipbeja.chat.databinding.ItemChatBinding

class ChatAdapter(private val onClick: (Contact) -> Unit) :
    RecyclerView.Adapter<ChatViewHolder>() {

    private var contacts: List<Contact> = emptyList()

    /**
     * Replaces the whole list and redraws it.
     * PT: Substitui a lista inteira e volta a desenhá-la.
     */
    @SuppressLint("NotifyDataSetChanged")
    fun setData(contacts: List<Contact>) {
        this.contacts = contacts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(contacts[position], onClick)
    }

    override fun getItemCount(): Int = contacts.size
}
