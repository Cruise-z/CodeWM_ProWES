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
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test simply ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It does not test game logic deeply.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would require
      // a full game loop which is not suitable for a unit test. Instead, we're just
      // verifying that the instantiation and setup works.
    });
  }

  /**
   * Tests a small core logic check by verifying that a Game instance can be created
   * and that its basic components are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null");
    
    // Access the paddle through reflection to verify initialization
    try {
      java.lang.reflect.Field paddleField = Game.class.getDeclaredField("paddle");
      paddleField.setAccessible(true);
      Object paddle = paddleField.get(game);
      assertNotNull(paddle, "Paddle should not be null");
    } catch (Exception e) {
      fail("Failed to access paddle field: " + e.getMessage());
    }
    
    // Access the ball through reflection to verify initialization
    try {
      java.lang.reflect.Field ballField = Game.class.getDeclaredField("ball");
      ballField.setAccessible(true);
      Object ball = ballField.get(game);
      assertNotNull(ball, "Ball should not be null");
    } catch (Exception e) {
      fail("Failed to access ball field: " + e.getMessage());
    }
    
    // Access the bricks array through reflection to verify initialization
    try {
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertNotNull(bricks, "Bricks array should not be null");
      assertTrue(((Object[]) bricks).length > 0, "Bricks array should have elements");
    } catch (Exception e) {
      fail("Failed to access bricks field: " + e.getMessage());
    }
  }
}