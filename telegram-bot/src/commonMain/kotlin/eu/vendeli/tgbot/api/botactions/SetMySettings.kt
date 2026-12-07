@file:Suppress("MatchingDeclarationName")

package eu.vendeli.tgbot.api.botactions

import eu.vendeli.tgbot.annotations.internal.TgAPI
import eu.vendeli.tgbot.interfaces.action.SimpleAction
import eu.vendeli.tgbot.interfaces.features.OptionsFeature
import eu.vendeli.tgbot.types.options.SetMySettingsOptions
import eu.vendeli.tgbot.utils.internal.getReturnType

@TgAPI
class SetMySettingsAction :
    SimpleAction<Boolean>(),
    OptionsFeature<SetMySettingsAction, SetMySettingsOptions> {
    override val options = SetMySettingsOptions()

    @TgAPI.Name("setMySettings")
    override val method = "setMySettings"
    override val returnType = getReturnType()
}

/**
 * Use this method to change the settings of the bot. Settings that aren't specified remain unchanged. Returns True on success.
 *
 * [Api reference](https://core.telegram.org/bots/api#setmysettings)
 * @param supportsInlineQueries Pass True to enable inline mode for the bot or False to disable it
 * @param inlineQueryPlaceholder New placeholder for inline queries, which is shown in the input field after the bot's username. Pass an empty string to use the default placeholder.
 * @param needsInlineQueryLocation Pass True to request the location of the user with every inline query to the bot or False to stop requesting it
 * @param inlineFeedbackShareDenominator Denominator of the share of chosen inline results received by the bot; the bot receives 1 out of inline_feedback_share_denominator chosen results. Must be one of 1, 10, 100, or 1000. Pass 0 to stop receiving chosen inline results.
 * @param canJoinGroups Pass True to allow adding the bot to groups or False to disallow it
 * @param canReadAllGroupMessages Pass True to disable privacy mode for the bot or False to enable it
 * @param canConnectToBusiness Pass True to allow connecting the bot to user accounts to manage them or False to disallow it
 * @param canManageBots Pass True to allow creating other bots that will be controlled by the bot or False to disallow it
 * @param supportsGuestQueries Pass True to allow guest queries to the bot from chats it isn't a member of or False to disallow them
 * @param supportsJoinRequestQueries Pass True to allow assigning the bot to process join request queries or False to disallow it
 * @param hasTopicsEnabled Pass True to enable forum topic mode in private chats with the bot or False to disable it
 * @param allowsUsersToCreateTopics Pass True to allow users to create and delete topics in private chats with the bot or False to disallow it
 * @param hasTopicSidebar Pass True to show topics in private chats with the bot in a sidebar or False to stop showing them in a sidebar
 * @param canCommunicateWithBots Pass True to allow the bot to communicate with other bots in groups, private chats, and through business accounts or False to disallow it
 * @param callbackQueryMode Mode in which the bot receives callback queries from buttons in messages sent by the bot. Must be one of "default" (the field message is always used and contains an InaccessibleMessage if the message is inaccessible to the bot), "auto" (the field inline_message_id is used instead of the field message if the message is inaccessible to the bot; the field message can still contain an inaccessible message if the message has just been deleted), or "inline" (the field inline_message_id is always used instead of the field message).
 * @returns [Boolean]
 */
@TgAPI
inline fun setMySettings() = SetMySettingsAction()
