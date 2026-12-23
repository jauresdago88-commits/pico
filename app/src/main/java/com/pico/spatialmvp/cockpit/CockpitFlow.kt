package com.pico.spatialmvp.cockpit

data class CockpitAction(
    val prompt: String,
    val toolResult: String,
    val requiresHumanApproval: Boolean
) {
    fun evaluateApproval(approvedByOperator: Boolean): String =
        if (!requiresHumanApproval || approvedByOperator) {
            "APPROVED: $toolResult"
        } else {
            "PENDING_APPROVAL: $prompt"
        }
}
