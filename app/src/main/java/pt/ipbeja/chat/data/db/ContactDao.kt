package pt.ipbeja.chat.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import pt.ipbeja.chat.data.entities.Contact
import pt.ipbeja.chat.data.entities.ContactWithMessages

@Dao
interface ContactDao {

    @Insert
    fun insert(contact: Contact): Long

    @Query("SELECT * FROM contacts where id = :id")
    fun getById(id: Long) : Contact

    @Query("SELECT * FROM contacts ORDER BY name COLLATE NOCASE")
    fun getAll(): List<Contact>

    /**
     * The contact AND its messages in one object (see ContactWithMessages).
     * The query only selects the contact; Room loads the messages itself because of @Relation.
     * @Transaction: Room runs two queries, this makes sure both see the same data.
     *
     * PT: O contacto E as suas mensagens num só objeto (ver ContactWithMessages).
     * A query só seleciona o contacto; o Room carrega as mensagens sozinho por causa do @Relation.
     * @Transaction: o Room faz duas queries, isto garante que ambas veem os mesmos dados.
     */
    @Transaction
    @Query("SELECT * FROM contacts WHERE id = :id")
    fun getContactWithMessages(id: Long): ContactWithMessages
}
