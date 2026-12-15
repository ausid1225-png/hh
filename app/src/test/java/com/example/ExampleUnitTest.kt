package com.example

import com.example.content.AthkarCategoryId
import com.example.content.VerifiedAthkarRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun verifiedAthkarCategoriesArePopulated() {
    AthkarCategoryId.entries.forEach { category ->
      val items = VerifiedAthkarRepository.byCategory(category)
      assertTrue("Category ${category.name} should not be empty", items.isNotEmpty())
      items.forEach { item ->
        assertTrue(item.arabicText.isNotBlank())
        assertTrue(item.reference.isNotBlank())
        assertTrue(item.targetCount >= 1)
      }
    }
    assertEquals(7, VerifiedAthkarRepository.tasbeehPresets.size)
  }
}
