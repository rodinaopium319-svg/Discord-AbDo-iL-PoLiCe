plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.abdo.discordweb"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.abdo.discordweb"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
