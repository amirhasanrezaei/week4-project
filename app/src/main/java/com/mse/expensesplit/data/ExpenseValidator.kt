package com.mse.expensesplit.data

data class ExpenseErrors(
    val title: String? = null,
    val amount: String? = null,
    val payer: String? = null,
    val participants: String? = null
) {
    val isValid: Boolean
        get() = title == null && amount == null && payer == null && participants == null
}

object ExpenseValidator {
    fun validate(
        title: String,
        amountText: String,
        payerId: String?,
        participantIds: List<String>,
        members: List<Member>
    ): ExpenseErrors {
        val amount = amountText.toLongOrNull()
        val memberIds = members.mapTo(mutableSetOf()) { it.id }
        return ExpenseErrors(
            title = if (title.isBlank()) "Enter a title." else null,
            amount = when {
                amountText.isBlank() -> "Enter an amount."
                amount == null -> "Enter a whole number of tomans."
                amount <= 0L -> "The amount must be more than zero."
                else -> null
            },
            payer = if (payerId !in memberIds) "Choose who paid." else null,
            participants = when {
                participantIds.isEmpty() -> "Choose at least one participant."
                participantIds.any { it !in memberIds } -> "Select participants from the group."
                else -> null
            }
        )
    }
}
