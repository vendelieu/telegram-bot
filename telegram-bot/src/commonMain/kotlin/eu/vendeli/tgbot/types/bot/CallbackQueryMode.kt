package eu.vendeli.tgbot.types.bot

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Mode in which the bot receives callback queries from buttons in messages sent by the bot, see `setMySettings`.
 */
@Serializable
enum class CallbackQueryMode {
    /**
     * The field `message` is always used and contains an InaccessibleMessage if the message is inaccessible to the bot.
     */
    @SerialName("default")
    Default,

    /**
     * The field `inline_message_id` is used instead of the field `message` if the message is inaccessible to the bot;
     * the field `message` can still contain an inaccessible message if the message has just been deleted.
     */
    @SerialName("auto")
    Auto,

    /**
     * The field `inline_message_id` is always used instead of the field `message`.
     */
    @SerialName("inline")
    Inline,
}
