package eu.vendeli

import BotTestContext
import eu.vendeli.tgbot.types.bot.BotFullInfo
import eu.vendeli.tgbot.types.msg.RichBlock
import eu.vendeli.tgbot.types.msg.RichText
import eu.vendeli.tgbot.types.webapp.WriteAccessAllowed
import eu.vendeli.tgbot.utils.common.serde
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe

class BotApi105TypesTest : BotTestContext() {
    @Test
    fun `BotFullInfo decodes getMe result`() {
        val info = serde.decodeFromString(
            BotFullInfo.serializer(),
            """
            {"id":700000001,"is_bot":true,"first_name":"bot","username":"test_bot",
            "active_usernames":["test_bot","alias_bot"],"can_join_groups":true,
            "can_read_all_group_messages":false,"supports_guest_queries":false,"supports_inline_queries":true,
            "inline_query_placeholder":"Search...","needs_inline_query_location":false,
            "can_connect_to_business":true,"has_main_web_app":false,"has_topics_enabled":true,
            "allows_users_to_create_topics":false,"has_topic_sidebar":true,"can_manage_bots":false,
            "supports_join_request_queries":false}
            """.trimIndent(),
        )

        info.id shouldBe 700000001L
        info.activeUsernames shouldBe listOf("test_bot", "alias_bot")
        info.inlineQueryPlaceholder shouldBe "Search..."
        info.supportsInlineQueries shouldBe true
        info.hasTopicSidebar shouldBe true
        info.needsInlineQueryLocation shouldBe false
    }

    @Test
    fun `WriteAccessAllowed decodes inviter`() {
        val invited = serde.decodeFromString(
            WriteAccessAllowed.serializer(),
            """{"inviter":{"id":1,"is_bot":false,"first_name":"Owner"}}""",
        )
        invited.inviter.shouldNotBeNull().firstName shouldBe "Owner"

        serde
            .decodeFromString(WriteAccessAllowed.serializer(), """{"from_request":true}""")
            .inviter
            .shouldBeNull()
    }

    @Test
    fun `expandable blockquote decodes nested blocks`() {
        val block = serde.decodeFromString(
            RichBlock.serializer(),
            """{"type":"expandable_blockquote","blocks":[{"type":"paragraph","text":"inner"}],"credit":"c"}""",
        )

        block shouldBe RichBlock.ExpandableBlockQuotation(
            listOf(RichBlock.Paragraph(RichText.Plain("inner"))),
            RichText.Plain("c"),
        )
    }
}
