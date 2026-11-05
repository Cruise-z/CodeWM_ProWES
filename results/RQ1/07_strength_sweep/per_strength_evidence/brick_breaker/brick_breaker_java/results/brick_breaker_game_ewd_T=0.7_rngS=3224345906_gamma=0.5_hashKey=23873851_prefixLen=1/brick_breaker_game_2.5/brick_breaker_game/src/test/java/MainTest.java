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
   * Test that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Test the basic functionality of the Game class initialization and core logic.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitializationAndBasicLogic() {
    // Create a game instance
    Game game = new Game();
    assertNotNull(game);

    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));

    // Verify that bricks are initialized correctly
    // Note: We can't directly access private fields, but we can check if the array exists
    // and has the correct size based on our constants
    try {
      var bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertNotNull(bricks);
      
      // Check that it's an array of the correct size
      assertTrue(bricks instanceof Brick[]);
      assertEquals(50, ((Brick[]) bricks).length);
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}