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

package com.caro.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game can be started.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // Verify that we can instantiate the main class
    Main main = new Main();
    assertNotNull(main);
    
    // Verify that the game field is initialized
    // Note: We cannot directly test the internal game field due to encapsulation,
    // but we can verify that the main method runs without throwing exceptions
    assertDoesNotThrow(() -> {
      // This simulates what happens in main()
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests a small core rule: valid move validation.
   * This verifies the functionality of the Rules class.
   */
  @Test
  public void testValidMoveValidation() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test valid move at position (0,0) with player 'X'
    assertTrue(rules.isValidMove(0, 0, 'X'), 
        "A move at an empty position with a valid player symbol should be valid");
    
    // Test valid move at position (14,14) with player 'O'
    assertTrue(rules.isValidMove(14, 14, 'O'), 
        "A move at an empty position with a valid player symbol should be valid");
    
    // Test invalid move - out of bounds
    assertFalse(rules.isValidMove(-1, 0, 'X'), 
        "A move with negative row coordinate should be invalid");
    assertFalse(rules.isValidMove(0, 15, 'X'), 
        "A move beyond board boundary should be invalid");
    
    // Test invalid move - occupied cell
    rules.recordMove(0, 0, 'X'); // Place a stone
    assertFalse(rules.isValidMove(0, 0, 'O'), 
        "A move on an occupied cell should be invalid");
    
    // Test invalid move - invalid player symbol
    assertFalse(rules.isValidMove(1, 1, 'Z'), 
        "A move with an invalid player symbol should be invalid");
  }
}