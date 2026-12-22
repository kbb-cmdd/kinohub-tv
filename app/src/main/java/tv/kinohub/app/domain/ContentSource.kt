package tv.kinohub.app.domain

data class ContentItem(val sourceId: String, val id: String, val title: String)
interface ContentSource {
    val id: String
    suspend fun search(query: String): List<ContentItem>
}
