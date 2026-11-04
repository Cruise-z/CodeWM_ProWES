/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be started and ended without exceptions.
   */
  @Test
  public void testGameLifecycle() {
    // Create a new game instance
    Game game = new Game();
    
    // Start the game
    game.startGame();
    
    // End the game
    game.endGame();
    
    // If we reach here without exception, the lifecycle is working
    assertTrue(true);
  }

  /**
   * Tests one small core rule: move validation.
   * Ensures that valid moves are accepted and invalid moves are rejected.
   */
  @Test
  public void testMoveValidation() {
    // Create a new rules instance
    Rules rules = new Rules();
    
    // Test valid move at position (0, 0)
    assertTrue(rules.isValidMove(0, 0));
    
    // Test invalid move at position (-1, 0) - out of bounds
    assertFalse(rules.isValidMove(-1, 0));
    
    // Test invalid move at position (0, -1) - out of bounds
    assertFalse(rules.isValidMove(0, -1));
    
    // Test invalid move at position (15, 0) - out of bounds
    assertFalse(rules.isValidMove(15, 0));
    
    // Test invalid move at position (0, 15) - out of bounds
    assertFalse(rules.isValidMove(0, 15));
    
    // Place a stone at (0, 0)
    rules.placeStone(0, 0);
    
    // Test that the same position is now invalid (occupied)
    assertFalse(rules.isValidMove(0, 0));
    
    // Test that a different position is still valid
    assertTrue(rules.isValidMove(0, 1));
  }
}