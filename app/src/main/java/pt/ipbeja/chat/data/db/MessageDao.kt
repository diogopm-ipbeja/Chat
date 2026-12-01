package pt.ipbeja.chat.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import pt.ipbeja.chat.data.entities.Message

@Dao
interface MessageDao {

    @Insert
    fun insert(message: Message): Long

    @Query("SELECT * FROM messages WHERE contactId = :contactId ORDER BY timestamp, id")
    fun getByContact(contactId: Long): List<Message>
}
