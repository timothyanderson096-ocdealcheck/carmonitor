package uk.co.ashunt.carmonitor.core

/** Supported webhook batching intervals; retain the legacy default for missing/invalid settings. */
object WebhookInterval {
    const val DEFAULT_SECONDS = 3
    const val DEFAULT_MILLIS = DEFAULT_SECONDS * 1000L
    val seconds = listOf(1, 2, DEFAULT_SECONDS, 5)

    fun normalize(value: Int): Int = if (value in seconds) value else DEFAULT_SECONDS

    fun milliseconds(value: Int): Long = normalize(value) * 1000L
}
