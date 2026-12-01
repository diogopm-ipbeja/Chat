package pt.ipbeja.chat.ui.contact

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import pt.ipbeja.chat.data.db.ChatDatabase
import pt.ipbeja.chat.data.entities.Contact

class CreateContactViewModel(application: Application) : AndroidViewModel(application) {

    private val database = ChatDatabase.getInstance(application)
    private val contactDao = database.contactDao()

    /**
     * Returns false if the name is missing (nothing is saved), true if the contact was saved.
     * PT: Devolve false se faltar o nome (nada é guardado), true se o contacto foi guardado.
     */
    fun save(name: String, phone: String): Boolean {
        val trimmedName = name.trim()
        val trimmedPhone = phone.trim()

        if (trimmedName.isEmpty()) return false

        contactDao.insert(Contact(name = trimmedName, phone = trimmedPhone.ifEmpty { null }))
        return true
    }
}
