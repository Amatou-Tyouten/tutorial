import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.dagger.hilt)
    alias(libs.plugins.compose.compiler)
}

val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")
if (localPropertiesFile.exists() && localPropertiesFile.isFile) {
    localPropertiesFile.inputStream().use { input ->
        localProperties.load(input)
    }
}

android {
    compileSdk = libs.versions.sdk.compile.get().toInt()

    defaultConfig {
        applicationId = "com.example.pecori"
        minSdk = libs.versions.sdk.min.get().toInt()
        targetSdk = libs.versions.sdk.target.get().toInt()
        versionCode = libs.versions.version.code.get().toInt()
        versionName = libs.versions.version.name.get()

        val apiKey = localProperties.getProperty("API_KEY", "")
        buildConfigField("String", "API_KEY", apiKey)
    }

    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true
        flavorDimensions.add("environment")
    }

    buildTypes {
        debug {
            // デフォルトのsigningConfigs.debugではなく、productFlavorにて定義したsigningConfigを用いる
            signingConfig = null
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    productFlavors {
        create("dev") {
            dimension = "environment"
            signingConfig = signingConfigs.findByName("debug")
            buildConfigField(
                "String",
                "PECORI_API_BASE_URL",
                "\"https://app.pecori-team-trainers.training.fdev2.net/api/v1/\"",
            )
        }
        create("prod") {
            dimension = "environment"
            // 研修用のため、productionでもdebug署名を用いる
            signingConfig = signingConfigs.findByName("debug")
            buildConfigField("String", "PECORI_API_BASE_URL", "\"http://localhost:9080/api/v1/\"")
        }
    }

    namespace = "com.example.pecori"
}

kotlin {
    jvmToolchain {
        (this).languageVersion.set(JavaLanguageVersion.of(17))
    }
}

dependencies {
    implementation(libs.core.ktx)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.material3)
    implementation(libs.activity.compose)
    implementation(libs.navigation.compose)
    implementation(libs.compose.preview)
    implementation(libs.compose.ui)
    debugImplementation(libs.compose.ui.tooling)
    implementation(libs.timber)

    implementation(libs.coroutines)
    implementation(libs.bundles.retrofit)
    implementation(libs.bundles.okhttp)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation.compose)
    implementation(libs.datastore)
    implementation(libs.coil.compose)
    kapt(libs.hilt.android.compiler)
}

kapt {
    correctErrorTypes = true
}
