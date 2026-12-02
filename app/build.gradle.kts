plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.mikael.clauderemoto"
    compileSdk = 34
    defaultConfig { applicationId = "com.mikael.clauderemoto"; minSdk = 30; targetSdk = 34; versionCode = 2; versionName = "1.1" }
    buildTypes { release { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("debug") } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("androidx.wear:wear-remote-interactions:1.0.0")
    implementation("androidx.concurrent:concurrent-futures:1.2.0") }
