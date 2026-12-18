package com.lelloman.androidoscopy.session

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalNetworkAccessTest {
    private fun problem(device: Int = 37, target: Int = 37, granted: Boolean = false, declared: Boolean = false) =
        localNetworkProblem(device, target, { granted }, { declared })

    @Test fun `older devices and targets need nothing`() {
        assertNull(problem(device = 36))
        assertNull(problem(target = 36))
    }

    @Test fun `a granted permission is enough`() = assertNull(problem(granted = true, declared = true))

    @Test fun `a declared permission must be granted`() =
        assertEquals(LOCAL_NETWORK_NOT_GRANTED, problem(declared = true))

    @Test fun `a missing declaration names the line to add`() {
        val message = problem()!!
        assertTrue(message, "<uses-permission android:name=\"android.permission.ACCESS_LOCAL_NETWORK\" />" in message)
    }
}
