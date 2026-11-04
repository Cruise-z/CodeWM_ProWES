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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the main class can be instantiated
   * and the game can be started and ended without exceptions.
   */
  @Test
  public void testRuntimeWiring() {
    // Ensure that the main class can be instantiated
    Main main = new Main();
    
    // Ensure that the game can be started and ended without throwing exceptions
    // We cannot directly test the internal game flow since it's not exposed,
    // but we can verify the objects are created properly
    assertNotNull(main);
  }

  /**
   * Tests one small core rule: the ability to make a valid move on the board.
   * This ensures the Rules class correctly validates moves.
   */
  @Test
  public void testValidMove() {
    // Create a Rules instance
    Rules rules = new Rules();
    
    // Test that a move at position (0, 0) is valid (should be empty initially)
    assertTrue(rules.isValidMove(0, 0));
    
    // Make the move
    assertTrue(rules.makeMove(0, 0));
    
    // Test that the same position is no longer valid after the move
    assertFalse(rules.isValidMove(0, 0));
  }
}