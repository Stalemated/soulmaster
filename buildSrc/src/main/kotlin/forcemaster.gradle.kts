import dev.kikugie.stonecutter.build.StonecutterBuildExtension

val sc = extensions.getByType<StonecutterBuildExtension>()

fun dependencyVersion(key: String): String = sc.properties.get<String>("deps.$key")

val compileMods = listOf(
    "maven.modrinth:forcemaster-rpg-class:${dependencyVersion("forcemaster")}",
    "maven.modrinth:spell-engine:${dependencyVersion("spell_engine")}-fabric",
    "maven.modrinth:spell-power:${dependencyVersion("spell_power")}-fabric",
)

val runtimeMods = listOf(
    "maven.modrinth:more-rpg-library:${dependencyVersion("more_rpg_library")}",
    "mod.azure.azurelibarmor:azurelibarmor-fabric-${sc.current.version}:${dependencyVersion("azurelib_armor")}",
    "me.shedaniel.cloth:cloth-config-fabric:${dependencyVersion("cloth_config")}",
    "dev.kosmx.player-anim:player-animation-lib-fabric:${dependencyVersion("player_anim")}",
    "dev.emi:trinkets:${dependencyVersion("trinkets")}",
    "dev.onyxstudios.cardinal-components-api:cardinal-components-base:${dependencyVersion("cardinal_components")}",
    "dev.onyxstudios.cardinal-components-api:cardinal-components-entity:${dependencyVersion("cardinal_components")}",
    "curse.maven:mmmmmmmmmmmm-225738:${dependencyVersion("target_dummy")}",
    "curse.maven:selene-499980:${dependencyVersion("moonlight")}",
)

val runtimeLibraries = listOf(
    "me.shedaniel.cloth:basic-math:${dependencyVersion("basic_math")}",
)

val tinyConfig = "com.github.ZsoltMolnarrr:TinyConfig:${dependencyVersion("tiny_config")}"

repositories {
    exclusiveContent {
        forRepository { maven("https://maven.shedaniel.me/") { name = "Shedaniel" } }
        filter { includeGroup("me.shedaniel.cloth") }
    }
    exclusiveContent {
        forRepository { maven("https://cursemaven.com") { name = "CurseMaven" } }
        filter { includeGroup("curse.maven") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.kosmx.dev/") { name = "KosmX" } }
        filter { includeGroup("dev.kosmx.player-anim") }
    }
    exclusiveContent {
        forRepository { maven("https://jitpack.io") { name = "JitPack" } }
        filter { includeGroup("com.github.ZsoltMolnarrr") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.azuredoom.com/mods") { name = "AzureDoom" } }
        filter { includeGroup("mod.azure.azurelibarmor") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.terraformersmc.com/releases") { name = "Trinkets" } }
        filter { includeGroup("dev.emi") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.ladysnake.org/releases") { name = "Ladysnake" } }
        filter { includeGroup("dev.onyxstudios.cardinal-components-api") }
    }
}

dependencies {
    compileMods.forEach {
        add("modCompileOnly", it) { isTransitive = false }
        add("modLocalRuntime", it) { isTransitive = false }
    }
    runtimeMods.forEach { add("modLocalRuntime", it) { isTransitive = false } }
    runtimeLibraries.forEach { add("localRuntime", it) { isTransitive = false } }

    add("implementation", tinyConfig) { isTransitive = false }
    add("include", tinyConfig) { isTransitive = false }
}
