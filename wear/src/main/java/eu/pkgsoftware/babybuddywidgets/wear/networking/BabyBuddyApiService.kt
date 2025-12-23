package eu.pkgsoftware.babybuddywidgets.wear.networking

import okhttp3.RequestBody
import retrofit2.http.*
import java.util.Date

interface BabyBuddyApiService {
    @GET("api/children/")
    suspend fun listChildren(@Query("limit") limit: Int = 100): PagedResponse<Child>

    @GET("api/timers/")
    suspend fun listTimers(@Query("child") childId: Int? = null): PagedResponse<Timer>

    @POST("api/timers/")
    suspend fun createTimer(@Body body: Map<String, Any?>): Timer

    @DELETE("api/timers/{id}/")
    suspend fun deleteTimer(@Path("id") id: Int)

    @PATCH("api/timers/{id}/restart/")
    suspend fun restartTimer(@Path("id") id: Int): Timer

    // Last Actions
    @GET("api/sleep/")
    suspend fun getSleep(@Query("child") childId: Int, @Query("limit") limit: Int = 1): PagedResponse<TimeEntry>

    @GET("api/feedings/")
    suspend fun getFeedings(@Query("child") childId: Int, @Query("limit") limit: Int = 1): PagedResponse<TimeEntry>

    @GET("api/changes/")
    suspend fun getChanges(@Query("child") childId: Int, @Query("limit") limit: Int = 1): PagedResponse<TimeEntry>

    @GET("api/tummy-times/")
    suspend fun getTummyTimes(@Query("child") childId: Int, @Query("limit") limit: Int = 1): PagedResponse<TimeEntry>

    @POST("api/sleep/")
    suspend fun createSleep(@Body body: Map<String, Any?>): TimeEntry

    @POST("api/feedings/")
    suspend fun createFeeding(@Body body: Map<String, Any?>): TimeEntry

    @POST("api/tummy-times/")
    suspend fun createTummyTime(@Body body: Map<String, Any?>): TimeEntry
}
