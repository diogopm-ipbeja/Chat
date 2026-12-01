package pt.ipbeja.chat.ui.chat

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import pt.ipbeja.chat.data.entities.Message
import pt.ipbeja.chat.databinding.ItemMessageReceivedBinding
import pt.ipbeja.chat.databinding.ItemMessageSentBinding
import pt.ipbeja.chat.ui.formatTime

/**
 * Two view types: messages I sent (bubble on the right) and messages I received (on the left).
 *
 * PT: Dois tipos de view: mensagens que enviei (balão à direita) e mensagens que recebi
 * (à esquerda).
 */
class MessageAdapter : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    private var messages: MutableList<Message> = mutableListOf()

    class MessageViewHolder(
        root: View,
        private val text: TextView,
        private val time: TextView
    ) : RecyclerView.ViewHolder(root) {

        fun bind(message: Message) {
            text.text = message.text
            time.text = formatTime(itemView.context, message.timestamp)
        }
    }

    /**
     * Replaces the whole list and redraws it (when the screen opens).
     * toMutableList(): the adapter keeps its own copy, so addMessage doesn't change the caller's list.
     * PT: Substitui a lista inteira e volta a desenhá-la (quando o ecrã abre).
     * toMutableList(): o adapter fica com a sua própria cópia, por isso o addMessage não altera
     * a lista de quem chamou.
     */
    @SuppressLint("NotifyDataSetChanged")
    fun setMessages(messages: List<Message>) {
        this.messages = messages.toMutableList()
        notifyDataSetChanged()
    }

    /**
     * Adds one new message at the end (after it was sent). Only that row is drawn.
     * PT: Adiciona uma mensagem nova no fim (depois de enviada). Só essa linha é desenhada.
     */
    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.lastIndex)
    }

    override fun getItemViewType(position: Int): Int {
        val message = messages[position]
        val sentByMe = message.sentByMe
        return if (sentByMe) SENT else RECEIVED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return if (viewType == SENT) {
            val binding = ItemMessageSentBinding.inflate(inflater, parent, false)
            MessageViewHolder(binding.root, binding.messageText, binding.messageTime)
        } else {
            val binding = ItemMessageReceivedBinding.inflate(inflater, parent, false)
            MessageViewHolder(binding.root, binding.messageText, binding.messageTime)
        }
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.bind(messages[position])
    }

    override fun getItemCount(): Int = messages.size


    companion object {
        private const val SENT = 0
        private const val RECEIVED = 1
    }

}
