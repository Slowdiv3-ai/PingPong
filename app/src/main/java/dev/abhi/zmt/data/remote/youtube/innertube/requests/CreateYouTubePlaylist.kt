package dev.abhi.zmt.data.remote.youtube.innertube.requests

import dev.abhi.zmt.data.remote.youtube.innertube.Innertube
import dev.abhi.zmt.data.remote.youtube.innertube.models.Context
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.Serializable

@Serializable private data class YtCreatePlaylistBody(val context: Context = Context.DefaultWeb, val title: String, val description: String = "", val privacyStatus: String = "PRIVATE", val videoIds: List<String> = emptyList())

suspend fun YtCreatePlaylistBody(title: String, description: String = "", videoIds: List<String> = emptyList()): String? = runCatching {
    val raw = Innertube.client.post("/youtubei/v1/playlist/create") {
        setBody(CreatePlaylistBody(title = title, description = description, videoIds = videoIds))
    }.bodyAsText()
    Regex("\"playlistId\"\\s*:\\s*\"([A-Za-z0-9_-]+)\"").find(raw)?.groupValues?.getOrNull(1)
}.getOrNull()
