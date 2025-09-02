pluginManagement {
            plugins {
                id("com.android.application") version "8.11.1"
                id("org.jetbrains.kotlin.android") version "1.9.23"
                // Adicione outros plugins necessários aqui
            }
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
            repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
            repositories {
                google()
                mavenCentral()
            }
        }

        rootProject.name = "SmartTest"
        include(":app")