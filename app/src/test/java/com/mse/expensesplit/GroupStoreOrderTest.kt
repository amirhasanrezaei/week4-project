package com.mse.expensesplit

import com.mse.expensesplit.data.GroupStore
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Test

class GroupStoreOrderTest {

    @Before
    fun setUp() {
        GroupStore.resetForTesting()
    }

    @Test
    fun createGroup_canBeFoundById() {
        val group = GroupStore.createGroup("Trip")

        assertNotNull(GroupStore.groupById(group.id))
    }

    @Test
    fun storeStartsEmpty() {
        assertEquals(0, GroupStore.allGroups().size)
    }
}
