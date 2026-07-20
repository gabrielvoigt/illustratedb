dependencies {
    intellijPlatform {
        bundledModule("intellij.platform.kernel.backend")
        bundledModule("intellij.platform.rpc.backend")
        bundledModule("intellij.platform.backend")

        bundledPlugin("org.jetbrains.kotlin")
        bundledModule("com.intellij.modules.json")
        bundledModule("com.intellij.properties")
        bundledModule("intellij.database.sql")
        bundledModule("intellij.database.sql.core.impl")
    }

    implementation(project(":shared"))
}
