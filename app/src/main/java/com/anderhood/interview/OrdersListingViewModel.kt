package com.anderhood.interview

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.io.IOException

/**
 * Problem Description:
 * A dashboard screen loads three independent network calls. Profile and orders are required.
 * Offers is a nice-to-have banner. The current load() crashes when offers fails, and it holds
 * back the whole screen while offers loads.
 *
 * Requirements:
 * 1. load() starts two independent launch blocks. One loads profile and orders. The other loads offers.
 * 2. Pair fail-fast: If profile or orders fails, the other is cancelled immediately and state.error is set.
 *    loading becomes false.
 * 3. Offers isolated: If offers fails, no crash, no effect on state, and offersState.offers stays null
 *    with loading = false.
 * 4. No blocking: Profile and orders appear as soon as both finish, regardless of how long offers takes.
 * 5. Cancellation: scope.cancel() cancels everything in flight. A cancelled load must never write an error state.
 * 6. CancellationException is always rethrown before any generic catch.
 *
 * Test Scenarios (add to main, print state and offersState after the wait):
 * - Scenario A: happy path | API setup: defaults | Wait: 600 ms | Expected: profile, orders and offers all filled
 * - Scenario B: offers fails | API setup: offersFails = true | Wait: 600 ms | Expected: profile and orders filled, offers = null, no crash
 * - Scenario C: slow offers | API setup: offersMs = 5000 | Wait: 600 ms | Expected: profile and orders already filled, offers still loading
 * - Scenario D: orders fails fast | API setup: ordersMs = 100, ordersFails = true, profileMs = 5000 | Wait: 300 ms | Expected: error set at about 100 ms, profile never completes
 * - Scenario E: cancelled | API setup: defaults, call scope.cancel() after 100 ms | Wait: 600 ms | Expected: no error state, loading stuck is acceptable, no crash
 */
class DashboardViewModel(private val api: FakeApi) {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _state = MutableStateFlow(DashboardState())
    val state: StateFlow<DashboardState> = _state

    private val _offersState = MutableStateFlow(OffersState())
    val offersState: StateFlow<OffersState> = _offersState

    fun load() {
        _state.update { state ->
            state.copy(loading = true)
        }
        _state.update { state ->
            state.copy(loading = true)
        }
        offersState.value.copy(loading = true)
        // YOUR CODE




    }
}

data class DashboardState(
    val profile: Profile? = null,
    val orders: Orders? = null,
    val error: String? = null,
    val loading: Boolean = false
)

data class OffersState(
    val offers: Offers? = null,
    val loading: Boolean = false
)
data class Profile(val name: String)
data class Orders(val ids: List<String>)
data class Offers(val codes: List<String>)

class FakeApi(
    private val profileMs: Long = 300, private val profileFails: Boolean = false,
    private val ordersMs: Long = 300,  private val ordersFails: Boolean = false,
    private val offersMs: Long = 300,  private val offersFails: Boolean = false
) {
    suspend fun profile(): Profile { delay(profileMs); if (profileFails) throw IOException("profile down"); return Profile("Vivek") }
    suspend fun orders(): Orders { delay(ordersMs); if (ordersFails) throw IOException("orders down"); return Orders(listOf("A1", "A2")) }
    suspend fun offers(): Offers { delay(offersMs); if (offersFails) throw IOException("offers down"); return Offers(listOf("SAVE10")) }
}
