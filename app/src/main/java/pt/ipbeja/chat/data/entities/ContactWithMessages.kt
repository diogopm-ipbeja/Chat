package pt.ipbeja.chat.data.entities

import androidx.room.Embedded
import androidx.room.Relation

/**
 * A contact together with all of its messages. Not a table: Room fills it from a query.
 *
 * @Embedded: the columns of Contact (id, name, phone) are read straight from the query
 *   result into the "contact" field, as if they were fields of this class.
 * @Relation: for that contact, Room runs a second query on the messages table
 *   (WHERE messages.contactId = contact.id) and puts the results in "messages".
 *
 * Because there are two queries, the DAO function must be annotated with @Transaction.
 *
 * PT: Um contacto juntamente com todas as suas mensagens. Não é uma tabela: o Room
 * preenche-o a partir de uma query.
 *
 * @Embedded: as colunas de Contact (id, name, phone) são lidas diretamente do resultado
 *   da query para o campo "contact", como se fossem campos desta classe.
 * @Relation: para esse contacto, o Room faz uma segunda query à tabela messages
 *   (WHERE messages.contactId = contact.id) e coloca os resultados em "messages".
 *
 * Como há duas queries, a função do DAO tem de ter a anotação @Transaction.
 */
data class ContactWithMessages(
    @Embedded val contact: Contact,

    @Relation(
        // column in Contact (the @Embedded entity)
        // PT: coluna em Contact (a entidade @Embedded)
        parentColumn = "id",
        // column in Message that points to the contact
        // PT: coluna em Message que aponta para o contacto
        entityColumn = "contactId"
    )
    val messages: List<Message>
)
