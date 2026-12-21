plugins { java; id("com.gradleup.shadow") version "9.4.1" }
repositories {
    maven("https://maven-central.storage-download.googleapis.com/maven2/")
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://maven.maxhenkel.de/repository/public")
    maven("https://maven.lavalink.dev/releases")
}
dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
    compileOnly("de.maxhenkel.voicechat:voicechat-api:2.6.0")
    implementation("dev.lavalink.youtube:v2:1.18.2") { exclude(group = "org.slf4j") }
    implementation("dev.arbjerg:lavaplayer:2.2.7") { exclude(group = "org.slf4j") }
}
java { toolchain.languageVersion.set(JavaLanguageVersion.of(25)) }
tasks.shadowJar { archiveFileName.set("EverMUSIC.jar"); mergeServiceFiles() }
