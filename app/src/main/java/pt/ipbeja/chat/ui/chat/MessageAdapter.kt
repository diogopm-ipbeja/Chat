package pt.ipbeja.chat.ui.chat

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
 * Receives the messages already loaded from the database. No notify call is needed for them:
 * the adapter is attached to the RecyclerView after it has its data, and the RecyclerView
 * reads getItemCount() when it first draws.
 *
 * PT: Dois tipos de view: mensagens que enviei (balão à direita) e mensagens que recebi
 * (à esquerda).
 *
 * Recebe as mensagens já carregadas da base de dados. Não é preciso notify para elas:
 * o adapter é ligado à RecyclerView depois de ter os dados, e a RecyclerView lê
 * getItemCount() quando desenha pela primeira vez.
 */
class MessageAdapter(
    private val messages: MutableList<Message>
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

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
     * Adds one new message at the end (after it was sent). Only that row is drawn.
     * PT: Adiciona uma mensagem nova no fim (depois de enviada). Só essa linha é desenhada.
     */
    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.lastIndex)
    }

    /**
     * Replaces the list with the messages loaded from the database (first load).
     * clear() first: if the view is created again, addAll alone would duplicate everything.
     * No notify: this is called before the adapter is attached to the RecyclerView.
     *
     * PT: Substitui a lista pelas mensagens carregadas da base de dados (primeira carga).
     * clear() primeiro: se a view for criada outra vez, só o addAll duplicaria tudo.
     * Sem notify: isto é chamado antes de o adapter ser ligado à RecyclerView.
     */
    fun setMessages(newMessages: List<Message>) {
        messages.clear()
        messages.addAll(newMessages)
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
