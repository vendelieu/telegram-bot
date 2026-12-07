package eu.vendeli.quarkus.extension

import eu.vendeli.tgbot.implementations.ClassManagerImpl
import eu.vendeli.tgbot.interfaces.ctx.ClassManager
import io.quarkus.arc.Arc
import jakarta.inject.Singleton
import kotlin.reflect.KClass

/**
 * Resolves handler classes from the CDI container.
 *
 * Classes that are not CDI beans, resolve to several beans, or are requested with constructor arguments
 * fall back to KtGram's default [ClassManagerImpl].
 */
@Singleton
class QuarkusClassManager : ClassManager {
    private val fallback = ClassManagerImpl()

    override fun getInstance(kClass: KClass<*>, vararg initParams: Any?): Any {
        if (initParams.isEmpty()) {
            // isResolvable is false for unsatisfied and for ambiguous beans, both fall back below.
            val bean = Arc.container().select(kClass.java)
            if (bean.isResolvable) return bean.get()
        }
        return fallback.getInstance(kClass, *initParams)
    }
}
