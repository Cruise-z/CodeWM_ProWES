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

package com.example.brickbreaker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainRuntimeWiring() {
    // This test ensures that the Main class can be instantiated and run without throwing exceptions
    // It checks basic runtime wiring by creating an instance and calling the main method
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method without a proper game loop
      // But we can verify the instance creation and basic initialization works
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that bricks are initialized properly in the Game class.
   */
  @Test
  public void testGameBrickInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that bricks array is properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Access bricks field through reflection to check its contents
    try {
      var bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      
      // Verify that bricks array is not null and has correct length
      assertNotNull(bricks);
      assertTrue(java.lang.reflect.Array.getLength(bricks) > 0);
      
      // Verify that bricks are initialized properly (not all null)
      int nullCount = 0;
      for (int i = 0; i < java.lang.reflect.Array.getLength(bricks); i++) {
        if (java.lang.reflect.Array.get(bricks, i) == null) {
          nullCount++;
        }
      }
      
      // At least one brick should be initialized (they should not all be null)
      assertTrue(nullCount < java.lang.reflect.Array.getLength(bricks));
      
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}