# Retrofit
-keepattributes Signature
-keepattributes Exceptions
-dontwarn okio.**
-dontwarn javax.annotation.**

# Kotlin Serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.SerializationKt
-keep,allowobfuscation,allowshrinking class kotlinx.serialization.* { *; }

# Hilt/Dagger
-keep class com.thalesnishida.portfolioapp.AppTemplateApplication { *; }
-keep class dagger.hilt.** { *; }
-keep interface dagger.hilt.** { *; }

# Models/DTOs (Evitar que serialização quebre se os nomes mudarem)
# Ajuste o pacote abaixo para onde ficarem seus DTOs
-keepclassmembers class com.thalesnishida.portfolioapp.data.remote.dto.** { *; }