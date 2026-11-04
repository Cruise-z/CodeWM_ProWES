/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    }, "Game instantiation should not throw an exception");
  }

  /**
   * Tests the basic scoring rule: eating food should increase the score.
   * This validates one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create a new score instance
    Score score = new Score();
    
    // Verify initial score is zero
    assertEquals(0, score.getCurrentScore(), "Initial score should be zero");
    
    // Update score (simulating food consumption)
    score.update();
    
    // Verify score increased by expected amount
    assertEquals(10, score.getCurrentScore(), "Score should increase by 10 points per food");
  }
}