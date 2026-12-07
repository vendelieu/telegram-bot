package eu.vendeli.tgbot.types.bot

import eu.vendeli.tgbot.types.component.IdLong
import kotlinx.serialization.Serializable

/**
 * This object contains full information about the bot itself.
 *
 * [Api reference](https://core.telegram.org/bots/api#botfullinfo)
 * @property id Unique identifier for this bot. This number may have more than 32 significant bits and some programming languages may have difficulty/silent defects in interpreting it. But it has at most 52 significant bits, so a 64-bit integer or double-precision float type is safe for storing this identifier.
 * @property isBot Always True
 * @property firstName Bot's first name
 * @property username Optional. Bot's username
 * @property activeUsernames Optional. If non-empty, the list of all active usernames of the bot
 * @property canJoinGroups True, if the bot can be added to groups
 * @property canReadAllGroupMessages True, if privacy mode is disabled for the bot
 * @property supportsGuestQueries True, if the bot supports guest queries from chats it is not a member of
 * @property supportsInlineQueries True, if the bot supports inline queries
 * @property inlineQueryPlaceholder Optional. Placeholder for inline queries, which is shown in the input field after the bot's username; omitted if the default placeholder is used
 * @property needsInlineQueryLocation True, if the bot requests the location of the user with every inline query
 * @property canConnectToBusiness True, if the bot can be connected to a user account to manage it
 * @property hasMainWebApp True, if the bot has a main Web App
 * @property hasTopicsEnabled True, if the bot has forum topic mode enabled in private chats
 * @property allowsUsersToCreateTopics True, if the bot allows users to create and delete topics in private chats
 * @property hasTopicSidebar True, if topics in private chats with the bot are shown in a sidebar
 * @property canManageBots True, if other bots can be created to be controlled by the bot
 * @property supportsJoinRequestQueries True, if the bot supports join request queries and can be assigned to process them
 */
@Serializable
data class BotFullInfo(
    override val id: Long,
    val isBot: Boolean,
    val firstName: String,
    val username: String? = null,
    val activeUsernames: List<String>? = null,
    val canJoinGroups: Boolean,
    val canReadAllGroupMessages: Boolean,
    val supportsGuestQueries: Boolean,
    val supportsInlineQueries: Boolean,
    val inlineQueryPlaceholder: String? = null,
    val needsInlineQueryLocation: Boolean,
    val canConnectToBusiness: Boolean,
    val hasMainWebApp: Boolean,
    val hasTopicsEnabled: Boolean,
    val allowsUsersToCreateTopics: Boolean,
    val hasTopicSidebar: Boolean,
    val canManageBots: Boolean,
    val supportsJoinRequestQueries: Boolean,
) : IdLong
