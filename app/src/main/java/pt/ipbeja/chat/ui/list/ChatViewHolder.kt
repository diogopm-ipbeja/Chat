package pt.ipbeja.chat.ui.list

import androidx.recyclerview.widget.RecyclerView
import pt.ipbeja.chat.data.entities.Contact
import pt.ipbeja.chat.databinding.ItemChatBinding

class ChatViewHolder(private val binding: ItemChatBinding) :
    RecyclerView.ViewHolder(binding.root) {

    fun bind(contact: Contact, onClick: (Contact) -> Unit) {
        binding.contactName.text = contact.name
        binding.root.setOnClickListener { onClick(contact) }
    }
}
