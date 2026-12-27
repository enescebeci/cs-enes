package com.enescebeci

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.ExtractorLink
import com.lagradost.cloudstream3.utils.newExtractorLink
import org.jsoup.nodes.Element

// Kendi sunucun ya da kullanim iznin olan bir site icin doldur.
// CSS seciciler ornektir, sitenin HTML yapisina gore degistir.
class SablonProvider : MainAPI() {
    override var mainUrl = "https://example.com"
    override var name = "Sablon"
    override var lang = "tr"
    override val hasMainPage = true
    override val supportedTypes = setOf(TvType.Movie)

    override val mainPage = mainPageOf("filmler" to "Filmler")

    // Ana sayfa listeleri
    override suspend fun getMainPage(page: Int, request: MainPageRequest): HomePageResponse {
        val doc = app.get("$mainUrl/${request.data}?page=$page").document
        val items = doc.select("div.item").mapNotNull { it.toResult() }
        return newHomePageResponse(request.name, items)
    }

    // Listedeki tek bir kart
    private fun Element.toResult(): SearchResponse? {
        val title = selectFirst("h3")?.text() ?: return null
        val href = fixUrlNull(selectFirst("a")?.attr("href")) ?: return null
        return newMovieSearchResponse(title, href, TvType.Movie) {
            posterUrl = fixUrlNull(selectFirst("img")?.attr("src"))
        }
    }

    // Arama
    override suspend fun search(query: String): List<SearchResponse> {
        val doc = app.get("$mainUrl/search", params = mapOf("q" to query)).document
        return doc.select("div.item").mapNotNull { it.toResult() }
    }

    // Detay sayfasi
    override suspend fun load(url: String): LoadResponse? {
        val doc = app.get(url).document
        val title = doc.selectFirst("h1")?.text() ?: return null
        return newMovieLoadResponse(title, url, TvType.Movie, url) {
            posterUrl = fixUrlNull(doc.selectFirst("img.poster")?.attr("src"))
            plot = doc.selectFirst("p.plot")?.text()
        }
    }

    // Oynatilacak video baglantisi
    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        val video = app.get(data).document.selectFirst("video source")?.attr("src") ?: return false
        callback(newExtractorLink(name, name, fixUrl(video)))
        return true
    }
}
