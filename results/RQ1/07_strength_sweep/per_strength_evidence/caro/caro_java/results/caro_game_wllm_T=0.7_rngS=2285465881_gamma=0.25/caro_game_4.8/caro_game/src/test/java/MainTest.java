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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates the bootstrap process and basic class interactions.
   */
  @Test
  public void testGameStartup() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that players were created correctly
    assertEquals('X', game.getPlayer1().getSymbol());
    assertEquals('O', game.getPlayer2().getSymbol());
    
    // Verify that rules were created
    assertTrue(game.getRules() != null);
  }

  /**
   * Tests one small core rule: move validation.
   * This ensures that the game rules correctly validate moves.
   */
  @Test
  public void testMoveValidation() {
    // Create a new game instance
    Game game = new Game();
    Rules rules = game.getRules();
    
    // Test valid move within board boundaries
    assertTrue(rules.isValidMove(0, 0));
    
    // Test invalid move outside board boundaries
    assertFalse(rules.isValidMove(-1, 0));
    assertFalse(rules.isValidMove(0, -1));
    assertFalse(rules.isValidMove(19, 0));
    assertFalse(rules.isValidMove(0, 19));
    
    // Test invalid move on occupied cell
    rules.makeMove(0, 0, 'X');
    assertFalse(rules.isValidMove(0, 0));
  }
  
  /**
   * Helper method to match JUnit assertion style.
   * This is a temporary workaround to avoid compilation errors due to missing import.
   */
  private static void assertFalse(boolean condition) {
    assertTrue(!condition);
  }
}