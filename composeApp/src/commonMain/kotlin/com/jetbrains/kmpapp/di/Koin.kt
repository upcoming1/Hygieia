package com.jetbrains.kmpapp


import com.jetbrains.kmpapp.data.HazardApi
import com.jetbrains.kmpapp.data.HazardRepository
import com.jetbrains.kmpapp.data.HazardStorage
import com.jetbrains.kmpapp.data.InMemoryHazardStorage
import com.jetbrains.kmpapp.data.InMemoryKitStorage
import com.jetbrains.kmpapp.data.InMemoryVictimStorage
import com.jetbrains.kmpapp.data.KitApi
import com.jetbrains.kmpapp.data.KitRepository
import com.jetbrains.kmpapp.data.KitStorage

import com.jetbrains.kmpapp.data.LocalHazardApi
import com.jetbrains.kmpapp.data.LocalKitApi
import com.jetbrains.kmpapp.data.LocalVictimApi

import com.jetbrains.kmpapp.data.VictimApi
import com.jetbrains.kmpapp.data.VictimRepository
import com.jetbrains.kmpapp.data.VictimStorage
import com.jetbrains.kmpapp.screens.detail.DetailViewModel
import com.jetbrains.kmpapp.screens.list.ListViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val dataModule = module {
    single {
        val json = Json { ignoreUnknownKeys = true }
        HttpClient {
            install(ContentNegotiation) {
                // TODO Fix API so it serves application/json
                json(json, contentType = ContentType.Any)
            }
        }
    }


    // 2. Register the Storage

    single<VictimApi> { LocalVictimApi() }
    single<VictimStorage> { InMemoryVictimStorage() }

    single<HazardApi> { LocalHazardApi() }
    single<HazardStorage> { InMemoryHazardStorage() }

    single<KitApi> { LocalKitApi() }
    single<KitStorage> { InMemoryKitStorage() }

    // 3. Register the Repository (it uses the two above)
    single {
        VictimRepository(get(), get()).apply {
            initialize()
        }
    }

    single {
        HazardRepository(get(), get()).apply {
            initialize()
        }
    }

    single {
        KitRepository(get(), get()).apply {
            initialize()
        }
    }
}

val viewModelModule = module {
    factoryOf(::ListViewModel)
    factoryOf(::DetailViewModel)
}

fun initKoin() {
    startKoin {
        modules(
            dataModule,
            viewModelModule,
        )
    }
}
