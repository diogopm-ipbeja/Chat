package pt.ipbeja.chat.ui

import android.content.Context
import android.text.format.DateFormat
import android.text.format.DateUtils
import java.util.Date

/**
 * "14:32" (or "2:32 PM", following the phone's settings).
 * PT: "14:32" (ou "2:32 PM", conforme as definições do dispositivo).
 */
fun formatTime(context: Context, timestamp: Long): String =
    DateFormat.getTimeFormat(context).format(Date(timestamp))

/**
 * Time if it's today, otherwise the short date. Used in the chat list.
 * PT: A hora se for hoje, senão a data curta. Usado na lista de conversas.
 */
fun formatTimeOrDate(context: Context, timestamp: Long): String =
    if (DateUtils.isToday(timestamp)) formatTime(context, timestamp)
    else DateFormat.getDateFormat(context).format(Date(timestamp))
