pluginManagement {
    repositories {
        if (providers.gradleProperty("wb.mavenLocal.include").orNull == "true") {
            mavenLocal()
        }
        maven("https://nexus.wildberries.ru/repository/android-releases/") {
            content {
                includeGroupByRegex("ru.wildberries.*")
                includeGroupByRegex("convention.*")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-huawei/") {
            content {
                includeGroupByRegex("com.huawei.*")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy/")
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-gradle-plugins/")
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-google/")
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-vkpartner/")
        maven("https://nexus.wildberries.ru/repository/astro-android/")
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        if (providers.gradleProperty("wb.mavenLocal.include").orNull == "true") {
            mavenLocal()
        }
        // Some old libs are published at jcenter only
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-wb-jcenter/") {
            content {
                includeGroup("com.appyvet")
                includeGroup("com.asksira.android")
                includeGroup("com.louiscad.splitties")
                includeGroup("com.theartofdev.edmodo")
                includeGroup("ru.egslava")
                includeModule("com.google.android", "flexbox")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-google/") {
            content {
                includeGroupByRegex("androidx.*")
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google\\.android.*")
                includeGroupByRegex("com\\.google\\.testing.*")
                includeGroup("com.google.ai.edge.litert")
                includeGroup("com.google.firebase")
                includeGroup("com.google.mlkit") // common, barcode-scanning-common
                includeGroup("com.google.net.cronet")
                includeGroup("org.chromium.net")
                includeGroup("com.google.ar")
                includeGroup("com.google.ai.edge.litert")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-jitpack/") {
            content {
                includeGroup("com.github.drawers")
                includeGroup("com.github.chrisbanes")
                includeGroup("com.github.josinSbazin")
                includeGroup("com.github.romansl") // sqlite-dbstat
                includeGroup("com.github.ruxbit.toothpick-ksp") // toothpick-ksp
                includeGroup("com.github.MasayukiSuda")
                includeGroup("com.github.tank777.expandable-recycler-view")
                includeGroup("com.github.zemtsovvu") // wb-shimmer-android
                includeGroup("com.github.androidmads") // QRGenerator
                includeGroup("com.github.badoo") // android-weak-handler
                includeGroup("com.github.bedrockstreaming.toothpick-ksp")
                // Для MTS BIO нужна зависимость "com.github.DartNyan4:renderscript-intrinsics-replacement-toolkit:13334e0efe"
                includeGroup("com.github.DartNyan4")
                includeGroup("com.github.maplibre.maplibre-navigation-android")
                includeGroup("com.github.maplibre")
                includeGroupByRegex("com\\.github\\.arello-mobile.*")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-huawei/") {
            content {
                includeGroupByRegex("com.huawei.*")
            }
        }
        maven("https://nexus.wildberries.ru/repository/android-releases/") {
            content {
                includeGroupByRegex("ru.mts.*")
                includeGroupByRegex("ru.wildberries.*")
                includeGroupByRegex("wildberries.*")
                includeGroupByRegex("ru.wibes.*")
                // Rule to take dependencies with -wb suffix from our nexus android-releases repository
                // dependencies can be forks with original group/module names. Every fork should have -wb suffix
                includeVersionByRegex(".*", ".*", ".*-wb")
                // Copy of https://gitlab.com/cromefire/detekt-gitlab-report
                includeGroup("com.gitlab.cromefire")
                includeGroup("com.github.stephanenicolas.toothpick.wb")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy-sdkpay-spayandroidsdkpackages/") {
            content {
                includeGroup("ru.spaymentsplus.libraries")
                includeGroup("zone.bi.bms")
            }
        }
        maven("https://nexus-proxy.wb.ru/repository/maven-proxy/")
        maven(url = "$rootDir/lib/nspk")
        maven(url = "https://nexus-proxy.wb.ru/repository/maven-proxy-vkpartner/")
        maven(url = "https://nexus.wildberries.ru/repository/android-design-system/")
        maven(url = "https://nexus.wildberries.ru/repository/astro-android/")
        maven(url = "https://nexus-hosted.wb.ru/repository/androidnative-maven2-release-public") {
            content {
                includeGroup("com.wb.taxi.client")
            }
        }
        mavenCentral()
    }
    val needAnalytics = providers.gradleProperty("wb.analytics.include").orNull == "true"
    if (needAnalytics) {
        logger.warn("Including :analytics build. wb.analytics.include=true")
        includeBuild("../wbanalytics2android") {
            dependencySubstitution {
                substitute(module("ru.wildberries:analytics2"))
                    .using(project(":library"))
            }
        }
    }
    if (providers.gradleProperty("wb.antibotcaptcha.include").orNull == "true") {
        logger.warn("Including antibotcaptcha. wb.antibotcaptcha.include=true")
        includeBuild("../antibot-sdk-kotlin-android") {
            dependencySubstitution {
                substitute(module("ru.wildberries:antibotsdk"))
                    .using(project(":antibotsdk"))
            }
        }
    }
    if (providers.gradleProperty("wb.detektrules.include").orNull == "true") {
        logger.warn("Including detektrules. wb.detektrules.include=true")
        includeBuild("codequality/detektrules") {
            dependencySubstitution {
                substitute(module("ru.wildberries:detektrules"))
                    .using(project(":"))
            }
        }
    }
}

rootProject.name = "My Application"
include(":app")
include(":somefeature")
include(":somelib")
