pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    // Hemos removido 'repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)'
    // para evitar el error de sintaxis que te aparecía.
    repositories {
        google()
        mavenCentral()
        // REPOSITORIO DE MAPBOX: Esta es la clave para solucionar los errores
        maven {
            url = uri("https://api.mapbox.com/downloads/v2/releases/maven")
        }
    }
}

rootProject.name = "mapa-inicio"
include(":app")