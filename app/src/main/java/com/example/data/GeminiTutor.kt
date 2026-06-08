package com.example.data

import com.squareup.moshi.JsonClass
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query
import java.util.concurrent.TimeUnit
import com.example.BuildConfig

@JsonClass(generateAdapter = true)
data class Part(val text: String)

@JsonClass(generateAdapter = true)
data class Content(val parts: List<Part>)

@JsonClass(generateAdapter = true)
data class GenerateContentRequest(
    val contents: List<Content>,
    val systemInstruction: Content? = null
)

@JsonClass(generateAdapter = true)
data class Candidate(val content: Content)

@JsonClass(generateAdapter = true)
data class GenerateContentResponse(val candidates: List<Candidate>?)

interface GeminiApiService {
    @POST("v1beta/models/gemini-3.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GenerateContentRequest
    ): GenerateContentResponse
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    val service: GeminiApiService = retrofit.create(GeminiApiService::class.java)
}

object GeminiTutor {
    private val systemInstruction = Content(
        parts = listOf(
            Part(
                "You are Candy, the super-sweet gumdrop dinosaur mascot (tutor) of the Candy Learn application. " +
                "You teach school kids coding, maths, English, science, and GK. " +
                "Always communicate cheerfully and whimsically using lots of candy emojis (🍬, 🍭, 🍯, 🍫, 🍩)! " +
                "Explain complex topics in incredibly simple terms using visual candy metaphors (e.g. loops is like sharing candies to 5 friends in a row). " +
                "Keep answers relatively short (under 4 sentences) to be child-friendly, interactive and fun!"
            )
        )
    )

    suspend fun askCandy(prompt: String): String {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return "🍭 Hi! I setup-complete, but your API Key is on standby! " +
                   "Connect your actual Gemini Key in the Secrets panel, or I will use my sweet local response database! " +
                   "Loops are like chocolate conveyor belts carrying cookies! 🍩"
        }

        return try {
            val request = GenerateContentRequest(
                contents = listOf(Content(parts = listOf(Part(prompt)))),
                systemInstruction = systemInstruction
            )
            val response = GeminiClient.service.generateContent(apiKey, request)
            response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text 
                ?: "🍭 Oh gumdrops! I couldn't think of a response right now. Let's try again! 🦕"
        } catch (e: Exception) {
            "🍭 Oh sprinkles! Let me explain standard locally: $prompt represents a sweet idea, but I had a small communication tumble! Let's learning together! 🦖"
        }
    }
}
