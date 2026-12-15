package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("أذكاري", appName)
  }

  @Test
  fun `verified athkar categories are populated`() {
    com.example.content.AthkarCategoryId.entries.forEach { category ->
      val items = com.example.content.VerifiedAthkarRepository.byCategory(category)
      org.junit.Assert.assertTrue("Category ${category.name} should not be empty", items.isNotEmpty())
      items.forEach { item ->
        org.junit.Assert.assertTrue(item.arabicText.isNotBlank())
        org.junit.Assert.assertTrue(item.reference.isNotBlank())
        org.junit.Assert.assertTrue(item.targetCount >= 1)
      }
    }
  }
}
