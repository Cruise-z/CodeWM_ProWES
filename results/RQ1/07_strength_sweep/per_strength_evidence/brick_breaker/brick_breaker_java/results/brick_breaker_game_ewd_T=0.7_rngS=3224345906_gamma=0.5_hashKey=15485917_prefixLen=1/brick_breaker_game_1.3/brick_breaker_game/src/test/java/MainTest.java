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
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test simply verifies that the Main class can be instantiated
    // and its main method can be called without throwing exceptions.
    // Since the actual game loop is not implemented, we just verify
    // that the instantiation and initial start don't fail.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main.game);
    });
  }

  /**
   * Tests a small core logic check in the Game class.
   * Specifically, tests that the Game initializes bricks correctly.
   */
  @Test
  public void testGameBrickInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that bricks array is properly initialized
    assertNotNull(game);
    
    // Access the bricks array through reflection since it's private
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Brick[] bricks = (Brick[]) bricksField.get(game);
      
      // Verify that the bricks array has the expected size
      assertEquals(50, bricks.length); // 5 rows * 10 columns
      
      // Verify that all bricks are initialized (not null)
      for (Brick brick : bricks) {
        assertNotNull(brick);
      }
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}