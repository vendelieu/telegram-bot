package eu.vendeli.tgbot.types.options

import eu.vendeli.tgbot.types.bot.CallbackQueryMode
import kotlinx.serialization.Serializable

/**
 * Set my settings options. Settings that aren't specified remain unchanged.
 *
 * @property supportsInlineQueries Pass True to enable inline mode for the bot or False to disable it
 * @property inlineQueryPlaceholder New placeholder for inline queries, which is shown in the input field after the
 * bot's username. Pass an empty string to use the default placeholder.
 * @property needsInlineQueryLocation Pass True to request the location of the user with every inline query to the bot
 * or False to stop requesting it
 * @property inlineFeedbackShareDenominator Denominator of the share of chosen inline results received by the bot;
 * the bot receives 1 out of inline_feedback_share_denominator chosen results. Must be one of 1, 10, 100, or 1000.
 * Pass 0 to stop receiving chosen inline results.
 * @property canJoinGroups Pass True to allow adding the bot to groups or False to disallow it
 * @property canReadAllGroupMessages Pass True to disable privacy mode for the bot or False to enable it
 * @property canConnectToBusiness Pass True to allow connecting the bot to user accounts to manage them
 * or False to disallow it
 * @property canManageBots Pass True to allow creating other bots that will be controlled by the bot
 * or False to disallow it
 * @property supportsGuestQueries Pass True to allow guest queries to the bot from chats it isn't a member of
 * or False to disallow them
 * @property supportsJoinRequestQueries Pass True to allow assigning the bot to process join request queries
 * or False to disallow it
 * @property hasTopicsEnabled Pass True to enable forum topic mode in private chats with the bot or False to disable it
 * @property allowsUsersToCreateTopics Pass True to allow users to create and delete topics in private chats
 * with the bot or False to disallow it
 * @property hasTopicSidebar Pass True to show topics in private chats with the bot in a sidebar
 * or False to stop showing them in a sidebar
 * @property canCommunicateWithBots Pass True to allow the bot to communicate with other bots in groups,
 * private chats, and through business accounts or False to disallow it
 * @property callbackQueryMode Mode in which the bot receives callback queries from buttons in messages sent by the bot
 */
@Serializable
data class SetMySettingsOptions(
    var supportsInlineQueries: Boolean? = null,
    var inlineQueryPlaceholder: String? = null,
    var needsInlineQueryLocation: Boolean? = null,
    var inlineFeedbackShareDenominator: Int? = null,
    var canJoinGroups: Boolean? = null,
    var canReadAllGroupMessages: Boolean? = null,
    var canConnectToBusiness: Boolean? = null,
    var canManageBots: Boolean? = null,
    var supportsGuestQueries: Boolean? = null,
    var supportsJoinRequestQueries: Boolean? = null,
    var hasTopicsEnabled: Boolean? = null,
    var allowsUsersToCreateTopics: Boolean? = null,
    var hasTopicSidebar: Boolean? = null,
    var canCommunicateWithBots: Boolean? = null,
    var callbackQueryMode: CallbackQueryMode? = null,
) : Options
