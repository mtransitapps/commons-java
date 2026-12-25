package org.mtransit.commons

import java.net.URL

object SourceUtils {

    private val LOG_TAG: String = SourceUtils::class.java.simpleName

    private val HOST_BLACK_LIST = listOf(
        "amazonaws.com",
        "azure-api.net",
        "azurefd.net",
        "github.com",
        "infra-hubup.fr",
        "googleapis.com",
        "google.com",
        "transitapp.com",
    )

    private val BLACK_LIST = listOf(
        "api",
        "assets",
        "azurefd",
        "azure-api",
        "cdn",
        "data",
        "gbfs",
        "gis",
        "gismaps",
        "gtfs",
        "gtfsapi",
        "gtfsproxy",
        "gtfs-api",
        "gtfs-static",
        "gtfs-realtime",
        "gtfs-prod",
        "inter",
        "maps",
        "opendata",
        "prod",
        "storage",
        "tirs",
        "transitapp",
        "webapps",
        "webapp",
        "web",
        "www",
        "1",
        "2",
        "3",
        "4",
        "5",
        "6",
        "7",
        "8",
        "9",
        "0"
    )

    @Suppress("PrintStackTrace") // used from JVM & Android
    @JvmStatic
    fun getSourceLabel(urlString: String): String {
        try {
            @Suppress("DEPRECATION") // since Java 20
            return urlString.takeIf { it.isNotBlank() }?.let { getSourceLabel(URL(urlString)) }.orEmpty()
        } catch (e: Exception) {
            System.err.println("$LOG_TAG: Error while parsing source label from URL '$urlString'!")
            e.printStackTrace()
            return "" // UI not compatible with null source label (2025-03-12)
        }
    }

    @Suppress("PrintStackTrace") // used from JVM & Android
    @JvmStatic
    fun getSourceLabel(url: URL): String {
        try {
            return url.host
                ?.split('.')?.takeLast(3)
                ?.takeIf { !HOST_BLACK_LIST.contains(it.takeLast(2).joinToString(separator = ".")) }
                ?.dropWhile(minSize = 2) { BLACK_LIST.contains(it) } // drop 1st elements if in black list
                ?.joinToString(separator = ".")
                .orEmpty() // UI not compatible with null source label (2025-03-12)
        } catch (e: Exception) {
            System.err.println("$LOG_TAG: Error while parsing source label from URL $url!")
            e.printStackTrace()
            return "" // UI not compatible with null source label (2025-03-12)
        }
    }
}
