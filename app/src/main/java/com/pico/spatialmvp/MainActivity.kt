package com.pico.spatialmvp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.pico.spatialmvp.cockpit.CockpitAction

class MainActivity : Activity() {
    private var approvedByOperator = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val action = CockpitAction(
            prompt = "Check release readiness for ticket OPS-101",
            toolResult = "All checks mock-verified in offline mode",
            requiresHumanApproval = true
        )

        val statusView = TextView(this).apply {
            textSize = 18f
            text = action.evaluateApproval(approvedByOperator)
        }

        val toggleButton = Button(this).apply {
            text = "Approuver opérateur"
            setOnClickListener {
                approvedByOperator = !approvedByOperator
                statusView.text = action.evaluateApproval(approvedByOperator)
                text = if (approvedByOperator) "Révoquer approbation" else "Approuver opérateur"
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            addView(statusView)
            addView(toggleButton)
        }

        setContentView(layout)
    }
}
