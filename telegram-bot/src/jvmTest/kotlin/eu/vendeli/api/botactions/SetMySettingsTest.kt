package eu.vendeli.api.botactions

import BotTestContext
import eu.vendeli.tgbot.api.botactions.setMySettings
import eu.vendeli.tgbot.types.bot.CallbackQueryMode
import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonPrimitive

class SetMySettingsTest : BotTestContext() {
    @Test
    fun `setMySettings sends only specified settings`() {
        setMySettings().apply {
            method shouldBe "setMySettings"
            parameters.isEmpty() shouldBe true
        }

        setMySettings()
            .options {
                supportsInlineQueries = true
                inlineQueryPlaceholder = ""
                inlineFeedbackShareDenominator = 10
                canReadAllGroupMessages = false
                hasTopicSidebar = true
                canCommunicateWithBots = false
                callbackQueryMode = CallbackQueryMode.Auto
            }.apply {
                parameters.keys shouldBe setOf(
                    "supports_inline_queries",
                    "inline_query_placeholder",
                    "inline_feedback_share_denominator",
                    "can_read_all_group_messages",
                    "has_topic_sidebar",
                    "can_communicate_with_bots",
                    "callback_query_mode",
                )
                parameters["supports_inline_queries"]?.jsonPrimitive?.boolean shouldBe true
                parameters["inline_query_placeholder"]?.jsonPrimitive?.content shouldBe ""
                parameters["inline_feedback_share_denominator"]?.jsonPrimitive?.int shouldBe 10
                parameters["can_read_all_group_messages"]?.jsonPrimitive?.boolean shouldBe false
                parameters["callback_query_mode"]?.jsonPrimitive?.content shouldBe "auto"
            }
    }
}
