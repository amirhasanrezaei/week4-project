package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
)

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = amountText.toLongOrNull()
        return ExpenseErrors(
            title = if (title.isBlank()) "Enter a title." else null,
            amount = if (amount == null || amount <= 0L) "Enter a positive whole amount." else null,
            payer = if (members.none { it.id == payerId }) "Select a payer from the group." else null,
            participants = if (participantIds.isEmpty()) "Select at least one participant." else null
        )
    }
}
