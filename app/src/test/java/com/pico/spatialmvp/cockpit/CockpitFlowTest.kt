package com.pico.spatialmvp.cockpit

import org.junit.Assert.assertEquals
import org.junit.Test

class CockpitFlowTest {
    @Test
    fun requiresApprovalBlocksUntilOperatorApproves() {
        val action = CockpitAction(
            prompt = "Check release readiness for ticket OPS-101",
            toolResult = "All checks mock-verified in offline mode",
            requiresHumanApproval = true
        )
        assertEquals(
            "PENDING_APPROVAL: Check release readiness for ticket OPS-101",
            action.evaluateApproval(approvedByOperator = false)
        )
        assertEquals(
            "APPROVED: All checks mock-verified in offline mode",
            action.evaluateApproval(approvedByOperator = true)
        )
    }
}
