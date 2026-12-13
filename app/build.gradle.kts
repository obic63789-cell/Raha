plugins {
    id("com.android.application")
}

android {
    namespace = "com.obic63789.raha"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.obic63789.raha"
        minSdk = 23
        targetSdk = 34
        versionCode = 2
        versionName = "1.1"
    }
}

val websiteAssetsDir = layout.buildDirectory.dir("generated/website-assets")

android.sourceSets.getByName("main").assets.srcDir(websiteAssetsDir)

val copyWebsiteAssets = tasks.register<Copy>("copyWebsiteAssets") {
    from(rootProject.file("index.html"))
    into(websiteAssetsDir)
}

tasks.named("preBuild").configure {
    dependsOn(copyWebsiteAssets)
}
