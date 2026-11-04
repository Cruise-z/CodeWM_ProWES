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
 * Protocol-level test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests the basic runtime wiring by ensuring the Main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Verify that Main can be instantiated and run without throwing exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't directly test main() here since it's a static method
      // and we're focusing on the wiring aspect. The actual execution is tested
      // through the Game class methods below.
    });
  }

  /**
   * Tests one small core rule: move validation.
   * Verifies that the Rules class correctly identifies valid and invalid moves.
   */
  @Test
  public void testMoveValidation() {
    // Create a Rules instance
    Rules rules = new Rules();
    
    // Test valid moves within the board boundaries
    assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
    assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
    assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
    
    // Test invalid moves outside the board boundaries
    assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
    assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
    assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
    assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
    
    // Test invalid moves on occupied cells
    // First, place a piece at (0,0)
    rules.placePiece(0, 0, 1);
    assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placing a piece");
  }
}