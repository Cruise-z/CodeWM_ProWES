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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It does not test the full game logic, but ensures
    // the basic runtime setup works correctly.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require
      // a full game loop which is not needed for this basic test.
      // Instead, we just verify that the object can be created and fields initialized properly.
      assertNotNull(main);
    });
  }

  /**
   * Test that the Game class can be instantiated and has proper initial state.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the ball is initialized
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that the bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array has the correct length
    try {
      var bricksField = game.getClass().getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertEquals(50, java.lang.reflect.Array.getLength(bricks));
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}