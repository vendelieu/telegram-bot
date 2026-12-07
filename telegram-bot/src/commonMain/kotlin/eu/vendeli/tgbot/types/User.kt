package eu.vendeli.tgbot.types

import eu.vendeli.tgbot.types.component.IdLong
import kotlinx.serialization.Serializable

/**
 * This object represents a Telegram user or bot.
 *
 * [Api reference](https://core.telegram.org/bots/api#user)
 * @property id Unique identifier for this user or bot. This number may have more than 32 significant bits and some programming languages may have difficulty/silent defects in interpreting it. But it has at most 52 significant bits, so a 64-bit integer or double-precision float type is safe for storing this identifier.
 * @property isBot True, if this user is a bot
 * @property firstName User's or bot's first name
 * @property lastName Optional. User's or bot's last name
 * @property username Optional. User's or bot's username
 * @property languageCode Optional. IETF language tag of the user's language
 * @property isPremium Optional. True, if this user is a Telegram Premium user
 * @property addedToAttachmentMenu Optional. True, if this user added the bot to the attachment menu
 */
@Serializable
data class User(
    override val id: Long,
    val isBot: Boolean,
    val firstName: String,
    val lastName: String? = null,
    val username: String? = null,
    val languageCode: String? = null,
    val isPremium: Boolean? = null,
    val addedToAttachmentMenu: Boolean? = null,
) : IdLong
