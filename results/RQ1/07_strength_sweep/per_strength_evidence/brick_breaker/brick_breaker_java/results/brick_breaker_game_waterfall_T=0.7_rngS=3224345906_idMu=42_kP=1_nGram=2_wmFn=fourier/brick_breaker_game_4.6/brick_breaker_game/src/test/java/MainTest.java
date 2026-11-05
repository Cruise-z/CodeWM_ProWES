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
    // which validates the basic runtime setup and wiring
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should start without throwing exceptions");
  }

  /**
   * Tests a small core logic check in the Game class to ensure basic functionality works.
   * Specifically, tests that bricks are initialized properly.
   */
  @Test
  public void testGameBrickInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that bricks array is properly initialized and has the correct size
    assertNotNull(game, "Game should be instantiated successfully");
    
    // Access the private bricks array via reflection to check its contents
    // This is a bit of a hack but necessary for testing private members
    try {
      var bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      
      assertNotNull(bricks, "Bricks array should not be null");
      assertTrue(bricks instanceof Brick[], "Bricks should be an array of Brick objects");
      
      // Check the length matches expected count
      int expectedCount = Game.BRICK_ROWS * Game.BRICK_COLS;
      assertEquals(expectedCount, java.lang.reflect.Array.getLength(bricks),
          "Bricks array should contain the expected number of bricks");
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}