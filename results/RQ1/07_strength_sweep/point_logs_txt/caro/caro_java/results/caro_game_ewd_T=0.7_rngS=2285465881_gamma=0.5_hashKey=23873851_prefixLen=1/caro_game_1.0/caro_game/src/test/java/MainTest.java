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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This verifies the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that players and rules are properly initialized
    assertEquals("Player 1", game.getPlayer1().getName());
    assertEquals("Player 2", game.getPlayer2().getName());
    
    // Verify that rules engine is initialized
    assertNotNull(game.getRules());
  }

  /**
   * Tests a basic core rule: move validation.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testMoveValidation() {
    // Create a game instance
    Game game = new Game();
    Rules rules = game.getRules();
    
    // Test valid move in the center of the board
    assertTrue(rules.isValidMove(7, 7));
    
    // Test invalid move - out of bounds
    assertFalse(rules.isValidMove(-1, 5));
    assertFalse(rules.isValidMove(15, 5));
    assertFalse(rules.isValidMove(5, -1));
    assertFalse(rules.isValidMove(5, 15));
    
    // Test invalid move - cell already occupied
    rules.placeMove(7, 7);
    assertFalse(rules.isValidMove(7, 7));
  }
  
  /**
   * Helper method to check if object is not null.
   * This avoids importing additional libraries for simple assertions.
   */
  private void assertNotNull(Object obj) {
    if (obj == null) {
      throw new AssertionError("Expected object to not be null");
    }
  }
}