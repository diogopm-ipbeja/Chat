package pt.ipbeja.chat.ui.chat

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.data.entities.Contact
import pt.ipbeja.chat.data.entities.Message
import kotlin.random.Random

/**
 * The SavedStateHandle holds the fragment's navigation arguments, so the ViewModel can
 * read the contactId itself. Still no factory needed: by viewModels() also knows how to
 * create a ViewModel with (Application, SavedStateHandle).
 *
 * The contact and the messages are loaded once, when the ViewModel is created. The
 * ViewModel survives rotations, so they are not loaded again when the screen rotates.
 *
 * PT: O SavedStateHandle contém os argumentos de navegação do fragment, por isso o
 * ViewModel pode ler o contactId sozinho. Continua a não ser preciso factory: o
 * by viewModels() também sabe criar um ViewModel com (Application, SavedStateHandle).
 *
 * O contacto e as mensagens são carregados uma vez, quando o ViewModel é criado. O
 * ViewModel sobrevive às rotações, por isso não são carregados outra vez quando o ecrã roda.
 */
class ChatViewModel(application: Application, savedStateHandle: SavedStateHandle) :
    AndroidViewModel(application) {

    private val args = ChatFragmentArgs.fromSavedStateHandle(savedStateHandle)
    private val contactId = args.contactId

    private val database = ChatDatabase.getInstance(application)
    private val contactDao = database.contactDao()
    private val messageDao = database.messageDao()

    val contact: Contact = contactDao.getById(contactId)

    // MutableList inside, read-only List outside: only the ViewModel adds messages.
    // PT: MutableList cá dentro, List só de leitura lá fora: só o ViewModel adiciona mensagens.
    private val _messages: MutableList<Message> = messageDao.getByContact(contactId).toMutableList()
    val messages: List<Message> get() = _messages

    /**
     * Saves the message and returns it (with the id from the database), so the screen can
     * show it. Returns null if the text is empty (nothing is saved).
     *
     * PT: Guarda a mensagem e devolve-a (com o id da base de dados), para o ecrã a poder
     * mostrar. Devolve null se o texto estiver vazio (nada é guardado).
     */
    fun sendMessage(text: String): Message? {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return null

        val sentByMe = Random.nextBoolean()
        val message = Message(contactId = contactId, text = trimmed, sentByMe = sentByMe)
        val id = messageDao.insert(message)

        val savedMessage = message.copy(id = id)
        _messages.add(savedMessage)
        return savedMessage
    }
}
