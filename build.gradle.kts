plugins {
    java
    alias(libs.plugins.springboot) apply false
}

// 提前捕获 libs，供后面的 allprojects 作用域内使用
val rootLibs = libs

allprojects {
    group = "com.surge.server"
    version = "0.0.1"

    repositories {
        mavenCentral()
    }

    // -------------------------------------------------------------
    // 跳过所有的空壳分组目录 (如 infra, modules)
    // 只有“叶子节点项目”和“根项目”会执行下面的 Java 编译与打包逻辑
    // -------------------------------------------------------------
    if (childProjects.isNotEmpty() && project != rootProject) return@allprojects

    apply(plugin = "java")

    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    // 根据目录结构自动生成打包前缀，如 `infra:orm` 会生成 `surge-infra-orm`
    val pathName = if (project == rootProject) "" else project.path.replace(':', '-').removePrefix("-")
    configure<BasePluginExtension> {
        archivesName.set(if (pathName.isEmpty()) "surge" else "surge-$pathName")
    }

    dependencies {
        // 统一版本管理：使用 enforcedPlatform 强制所有模块严格遵守 Spring Boot BOM 版本，防止第三方库越级
        implementation(enforcedPlatform(rootLibs.spring.boot.dependencies))
        
        // 使得所有模块都可以提取 Javadoc 到运行时供 SpringDoc 读取
        annotationProcessor(rootLibs.therapi.javadoc.scribe)
        // 供代码里获取 javadoc 的 API
        implementation(rootLibs.therapi.javadoc)

        // 统一注解处理器：Lombok 与 Jimmer
        compileOnly(rootLibs.lombok)
        annotationProcessor(rootLibs.lombok)

        testCompileOnly(rootLibs.lombok)
        testAnnotationProcessor(rootLibs.lombok)

        // 统一测试框架
        testImplementation(rootLibs.spring.boot.starter.test)
    }

    tasks.withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.compilerArgs.add("-parameters")
    }
}

