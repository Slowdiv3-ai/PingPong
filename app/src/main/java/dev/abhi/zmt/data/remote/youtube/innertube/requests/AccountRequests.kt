
package dev.abhi.zmt.data.remote.youtube.innertube.requests

import dev.abhi.zmt.data.remote.youtube.innertube.Innertube
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.serialization.Serializable

@Serializable
data class LikeBody(
    val target: Target
) {
    @Serializable
    data class Target(
        val videoId: String? = null,
        val playlistId: String? = null
    )
}

@Serializable
data class CreatePlaylistBody(
    val title: String,
    val description: String? = null
)

@Serializable
data class CreatePlaylistResponse(
    val playlistId: String?
)

suspend fun Innertube.likeTrack(videoId: String): Boolean = runCatching {
    client.post("/youtubei/v1/like/like") {
        setBody(LikeBody(target = LikeBody.Target(videoId = videoId)))
    }.status.value in 200..299
}.getOrDefault(false)

suspend fun Innertube.removeLikeTrack(videoId: String): Boolean = runCatching {
    client.post("/youtubei/v1/like/removelike") {
        setBody(LikeBody(target = LikeBody.Target(videoId = videoId)))
    }.status.value in 200..299
}.getOrDefault(false)

suspend fun Innertube.createYouTubePlaylist(title: String, description: String? = null): String? = runCatching {
    val resp = client.post("/youtubei/v1/playlist/create") {
        setBody(CreatePlaylistBody(title = title, description = description))
    }.body<CreatePlaylistResponse>()
    resp.playlistId
}.getOrNull()
