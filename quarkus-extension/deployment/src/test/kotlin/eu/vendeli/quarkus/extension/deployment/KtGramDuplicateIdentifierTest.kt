package eu.vendeli.quarkus.extension.deployment

import eu.vendeli.tgbot.interfaces.helper.ContextLoader
import io.quarkus.test.QuarkusExtensionTest
import org.junit.jupiter.api.Assertions.fail
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.RegisterExtension

/** Two bots left on the default identifier would match the same BotConfiguration, so startup must fail. */
class KtGramDuplicateIdentifierTest {
    @Test
    fun `startup fails for duplicated bot identifiers`() {
        fail<Unit>("The application should not start")
    }

    companion object {
        @JvmField
        @RegisterExtension
        val test: QuarkusExtensionTest = QuarkusExtensionTest()
            .withApplicationRoot { jar ->
                jar.addAsServiceProvider(ContextLoader::class.java, KtGramExtensionTest.EmptyContextLoader::class.java)
            }.overrideConfigKey("platform.quarkus.native.builder-image", "mandrel")
            .overrideConfigKey("ktgram.auto-start-polling", "false")
            .overrideConfigKey("ktgram.bot[0].token", "1:first")
            .overrideConfigKey("ktgram.bot[1].token", "2:second")
            .assertException { error ->
                val messages = generateSequence(error) { it.cause }.mapNotNull { it.message }.toList()
                check(messages.any { "Bot identifiers must be unique" in it }) { "Unexpected failure: $messages" }
            }
    }
}
