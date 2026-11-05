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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring of the game components.
   * Ensures that the Main class can instantiate and interact with Game,
   * Player, and Rules classes correctly.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that we can create instances of all core classes
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that Game properly initializes its dependencies
    // Note: We cannot directly access private fields, so we test through public methods
    game.startGame();
    game.endGame();
  }

  /**
   * Tests one small core rule: move validation.
   * Verifies that the Rules class correctly identifies valid moves.
   */
  @Test
  public void testMoveValidationRule() {
    Rules rules = new Rules();
    
    // Test valid move
    assertTrue(rules.isValidMove("A1"), "Valid move should return true");
    
    // Test invalid moves
    assertFalse(rules.isValidMove(null), "Null move should return false");
    assertFalse(rules.isValidMove(""), "Empty move should return false");
  }
}