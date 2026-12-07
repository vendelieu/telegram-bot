@file:Suppress("MatchingDeclarationName")

package eu.vendeli.tgbot.api.botactions

import eu.vendeli.tgbot.annotations.internal.TgAPI
import eu.vendeli.tgbot.interfaces.action.SimpleAction
import eu.vendeli.tgbot.types.bot.BotFullInfo
import eu.vendeli.tgbot.utils.internal.getReturnType

@TgAPI
class GetMeAction : SimpleAction<BotFullInfo>() {
    @TgAPI.Name("getMe")
    override val method = "getMe"
    override val returnType = getReturnType()
}

/**
 * A simple method for testing your bot's authentication token. Requires no parameters. Returns information about the bot in the form of a BotFullInfo object.
 *
 * [Api reference](https://core.telegram.org/bots/api#getme)
 *
 * @returns [BotFullInfo]
 */
@TgAPI
inline fun getMe() = GetMeAction()
