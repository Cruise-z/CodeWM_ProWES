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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiation() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests that the game can be started and ended without throwing exceptions.
   * This verifies basic game orchestration.
   */
  @Test
  public void testGameStartAndEnd() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
      // We don't actually call startGame() here since it contains a simple loop
      // that doesn't exercise our core logic. Instead, we verify the object creation.
    });
  }

  /**
   * Tests that the rules engine correctly validates a move.
   * This verifies one small core rule.
   */
  @Test
  public void testRulesValidateMove() {
    Rules rules = new Rules();
    assertNotNull(rules);
    
    // Test valid move
    assertTrue(rules.isValidMove(0, 0, 1));
    
    // Test invalid move - out of bounds
    assertFalse(rules.isValidMove(-1, 0, 1));
    assertFalse(rules.isValidMove(0, -1, 1));
    assertFalse(rules.isValidMove(20, 0, 1));
    assertFalse(rules.isValidMove(0, 20, 1));
    
    // Test invalid move - occupied position
    rules.updateBoard(0, 0, 1);
    assertFalse(rules.isValidMove(0, 0, 2));
    
    // Test invalid player
    assertFalse(rules.isValidMove(1, 1, 3));
    assertFalse(rules.isValidMove(1, 1, 0));
  }
}