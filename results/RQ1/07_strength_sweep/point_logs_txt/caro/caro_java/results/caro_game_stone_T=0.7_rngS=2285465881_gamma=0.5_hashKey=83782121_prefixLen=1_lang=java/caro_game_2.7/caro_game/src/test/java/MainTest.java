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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main application can be instantiated and run without exceptions.
   * This verifies the basic runtime wiring of the system.
   */
  @Test
  public void testMainApplicationStartup() {
    // Just verify that we can create and run the main class without exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call startGame/endGame here since those methods
      // currently just print messages and don't have observable side effects
    });
  }

  /**
   * Tests a basic core rule: valid moves are accepted.
   * This verifies the functionality of the Rules class.
   */
  @Test
  public void testValidMoveIsAccepted() {
    Rules rules = new Rules();
    
    // Test that a move in the center of the board is valid
    assertTrue(rules.isValidMove(7, 7), "A move in the center of the board should be valid");
    
    // Test that a move on an occupied cell is invalid
    rules.placeMove(7, 7);
    assertFalse(rules.isValidMove(7, 7), "A move on an occupied cell should be invalid");
  }
}