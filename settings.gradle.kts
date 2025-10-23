pluginManagement {
    repositories {
        mavenLocal()
        maven {
            url = uri("http://10.12.76.10:8080/content/groups/public")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("https://jitpack.io")
        }
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            url = uri("http://10.12.76.10:8080/content/repositories/snapshots")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("http://10.12.76.10:8080/content/groups/public")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("https://jitpack.io")
        }
        mavenLocal()
    }

}

rootProject.name = "GitLabIntegrationLibraryTest"
include(":app")
 