package pt.ipbeja.chat.ui.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.data.entities.Contact

/**
 * AndroidViewModel: like ViewModel, but receives the Application, which we use to get
 * the database. No factory is needed: by viewModels() knows how to create it.
 *
 * PT: AndroidViewModel: como o ViewModel, mas recebe a Application, que usamos para obter
 * a base de dados. Não é preciso factory: o by viewModels() sabe criá-lo.
 */
class ChatListViewModel(application: Application) : AndroidViewModel(application) {

    private val database = ChatDatabase.getInstance(application)
    private val contactDao = database.contactDao()

    /**
     * Reads the contacts from the database every time it's called.
     * Not kept in a field: this ViewModel stays alive while the create-contact screen is open,
     * so a list loaded once would miss the new contact when we come back.
     *
     * PT: Lê os contactos da base de dados sempre que é chamada.
     * Não fica guardada num campo: este ViewModel continua vivo enquanto o ecrã de criar
     * contacto está aberto, por isso uma lista carregada uma só vez não teria o contacto novo
     * quando voltamos.
     */
    fun getContacts(): List<Contact> = contactDao.getAll()
}
