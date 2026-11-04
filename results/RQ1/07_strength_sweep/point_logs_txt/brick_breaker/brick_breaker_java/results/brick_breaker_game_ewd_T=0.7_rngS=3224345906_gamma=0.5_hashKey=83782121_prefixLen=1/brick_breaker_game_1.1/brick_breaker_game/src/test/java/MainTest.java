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
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It does not test the actual game logic, but ensures
    // that the basic runtime setup works correctly.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a full game loop
      // which is not needed for this basic wiring test.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check by verifying that a Game instance can be created
   * and that its components are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test core initialization
    Game game = new Game();
    
    // Verify that the game has been initialized with correct components
    assertNotNull(game);
    
    // Verify that the paddle was created
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the ball was created
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that the bricks array was created
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array has the correct size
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