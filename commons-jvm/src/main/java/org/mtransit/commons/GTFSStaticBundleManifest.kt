package org.mtransit.commons

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GTFSStaticBundleManifest(
    @SerialName("format_version")
    val formatVersion: Int,
    @SerialName("schema_version")
    val schemaVersion: Int,
    @SerialName("generation")
    val generation: String,
    @SerialName("db_version")
    val dbVersion: Int,
    @SerialName("first_departure_in_sec")
    val firstDepartureInSec: Int,
    @SerialName("last_departure_in_sec")
    val lastDepartureInSec: Int,
    @SerialName("byte_length")
    val byteLength: Long,
    @SerialName("sha256")
    val sha256: String,
    @SerialName("table_counts")
    val tableCounts: Map<String, Long>,
    @SerialName("raw_payload_bytes")
    val rawPayloadBytes: Long,
    @SerialName("stored_payload_bytes")
    val storedPayloadBytes: Long,
    @SerialName("sqlite_version")
    val sqliteVersion: String,
)
