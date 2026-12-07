package eu.vendeli.tgbot.types.passport

import kotlinx.serialization.Serializable

/**
 * Describes Telegram Passport data shared with the bot by the user.
 *
 * [Api reference](https://core.telegram.org/bots/api#passportdata)
 * @property data Array with information shared with the bot about documents and other Telegram Passport elements
 * @property credentials Encrypted credentials required to decrypt the data
 */
@Serializable
data class PassportData(
    val data: List<EncryptedPassportElement>,
    val credentials: EncryptedCredentials,
)
