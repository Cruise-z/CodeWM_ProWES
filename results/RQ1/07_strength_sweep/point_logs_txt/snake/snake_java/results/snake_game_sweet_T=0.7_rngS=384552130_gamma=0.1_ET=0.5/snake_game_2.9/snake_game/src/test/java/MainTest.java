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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
    
    // Verify that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> game.start());
  }

  /**
   * Tests the basic scoring rule: score increases by 10 when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreUpdateRule() {
    // Create a new score instance
    Score score = new Score();
    
    // Verify initial score is zero
    assertEquals(0, score.getCurrentScore());
    
    // Update score (simulating food consumption)
    score.update();
    
    // Verify score increased by 10
    assertEquals(10, score.getCurrentScore());
    
    // Update score again
    score.update();
    
    // Verify score increased to 20
    assertEquals(20, score.getCurrentScore());
  }
}