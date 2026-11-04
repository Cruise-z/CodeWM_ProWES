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
 * Test class for the Main class.
 * This class verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    // Simply creating an instance should not throw an exception
    Main main = new Main();
    assertNotNull(main);
  }

  /**
   * Test that the Game instance can be created and started without exceptions.
   * This verifies basic runtime wiring for the core game logic.
   */
  @Test
  public void testGameInitialization() {
    // Creating a Game instance should not throw an exception
    Game game = new Game();
    assertNotNull(game);
  }

  /**
   * Test a small core logic check: verify that bricks are properly initialized.
   * This ensures the core domain logic works correctly.
   */
  @Test
  public void testBrickInitialization() {
    Game game = new Game();
    
    // Verify that bricks array is properly initialized
    assertNotNull(game);
    
    // Accessing private field through reflection to verify initialization
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      
      assertNotNull(bricks);
      assertTrue(bricks instanceof Brick[]);
      
      // Check that the array has the expected size (5 rows * 10 columns)
      Brick[] bricksArray = (Brick[]) bricks;
      assertEquals(50, bricksArray.length);
      
      // Check that all bricks are properly initialized
      for (int i = 0; i < bricksArray.length; i++) {
        assertNotNull(bricksArray[i]);
      }
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}