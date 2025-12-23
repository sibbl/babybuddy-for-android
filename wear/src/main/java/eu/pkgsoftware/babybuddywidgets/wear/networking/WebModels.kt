package eu.pkgsoftware.babybuddywidgets.wear.networking

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Date

@JsonIgnoreProperties(ignoreUnknown = true)
data class Child(
    val id: Int,
    val slug: String,
    @JsonProperty("first_name") val firstName: String,
    @JsonProperty("last_name") val lastName: String
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class Timer(
    val id: Int,
    @JsonProperty("child") val childId: Int?,
    val name: String?,
    val start: Date?,
    val end: Date?,
    val active: Boolean?,
    @JsonProperty("user") val userId: Int?
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class TimeEntry(
    val id: Int,
    val start: Date,
    val end: Date?
)

@JsonIgnoreProperties(ignoreUnknown = true)
data class PagedResponse<T>(
    val count: Int,
    val results: List<T>
)
