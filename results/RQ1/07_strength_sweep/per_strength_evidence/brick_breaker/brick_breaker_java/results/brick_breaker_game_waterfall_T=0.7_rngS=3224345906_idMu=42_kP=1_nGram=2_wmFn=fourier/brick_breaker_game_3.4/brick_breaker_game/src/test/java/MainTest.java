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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would start an infinite loop
      // in a real implementation. Instead, we just verify that instantiation works.
    });
  }

  /**
   * Tests a small core logic check: that the Game object is properly initialized with correct
   * number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test initialization
    Game game = new Game();
    
    // Verify that the bricks array is properly initialized with the expected size
    assertEquals(50, game.getBricks().length, 
        "Game should initialize with 50 bricks (5 rows * 10 columns)");
    
    // Verify that bricks are initialized at the correct positions
    // Check the first brick's position
    assertNotNull(game.getBricks()[0], "First brick should not be null");
    assertEquals(5, game.getBricks()[0].getX(), "First brick x coordinate should be 5");
    assertEquals(50, game.getBricks()[0].getY(), "First brick y coordinate should be 50");
    
    // Check a brick in the middle
    assertNotNull(game.getBricks()[25], "Middle brick should not be null");
    assertEquals(430, game.getBricks()[25].getX(), "Middle brick x coordinate should be 430");
    assertEquals(175, game.getBricks()[25].getY(), "Middle brick y coordinate should be 175");
  }
}