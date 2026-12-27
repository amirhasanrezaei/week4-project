package com.mse.expensesplit

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mse.expensesplit.data.GroupStore
import com.mse.expensesplit.ui.screens.GroupScreen
import com.mse.expensesplit.ui.theme.ExpenseSplitTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IncompleteExpenseTest {
    @get:Rule
    val rule = createComposeRule()

    @Test
    fun submitIncompleteExpense_showsInlineErrorsAndKeepsReceiptEmpty() {
        val group = GroupStore.createGroup("Trip")
        listOf("Sara", "Ali", "Nima").forEach { GroupStore.addMember(group.id, it) }
        rule.setContent { ExpenseSplitTheme { GroupScreen(group.id) } }

        rule.onNodeWithTag("saveExpense").performScrollTo().performClick()

        val expectedErrors = mapOf(
            "titleError" to "Enter a title.",
            "amountError" to "Enter an amount.",
            "payerError" to "Choose who paid.",
            "participantsError" to "Choose at least one participant."
        )
        expectedErrors.forEach { (tag, message) ->
            rule.onNodeWithTag(tag).performScrollTo().assertIsDisplayed().assertTextEquals(message)
        }
        rule.onNodeWithTag("receiptEmpty").performScrollTo().assertIsDisplayed()
        rule.onNodeWithTag("receiptRow").assertDoesNotExist()
    }
}
