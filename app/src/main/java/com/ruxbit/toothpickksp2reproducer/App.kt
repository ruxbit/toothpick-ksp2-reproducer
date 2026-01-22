package com.ruxbit.toothpickksp2reproducer

import android.app.Application
import android.content.Context
import android.util.Log
import com.ruxbit.somefeature.AppDatabase
import com.ruxbit.somefeature.Fefe
import com.ruxbit.somefeature.Member
import com.ruxbit.somefeature.SingleIntStorage
import com.ruxbit.somefeature.SomeUseCase
import kotlinx.coroutines.runBlocking
import toothpick.config.Module
import toothpick.ktp.KTP
import toothpick.ktp.extension.getInstance
import javax.inject.Inject
import javax.inject.Scope

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        val scope = KTP.openScope(AppScope::class.java)

        scope.installModules(object : Module() {
            init {
                bind(Context::class.java).toInstance(applicationContext)
            }
        })

        val pepega = scope.getInstance<Main>()
        pepega.main()

        val member = Member()
        scope.inject(member)
        member.member()

    }
}

class Main @Inject constructor(
    private val fefe: Fefe,
    private val someUseCase: SomeUseCase,
) {
    fun main() {
        Log.i("asdf", "main")
        fefe.fefe()

        runBlocking {
            someUseCase.dodo()
        }
    }
}


/**
 * Классы этого скоупа будут жить всё время жизни приложения.
 */
@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class AppScope

//internal class TestApplicationModule(application: Application) : Module() {
//
//    init {
//        bind
//    }
//}
