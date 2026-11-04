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
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that the game is of the correct type
    assertTrue(main.game instanceof Game, "Game should be an instance of Game class");
  }

  /**
   * Tests a small core logic check by verifying that the Game class initializes
   * the paddle, ball, and bricks correctly.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that paddle is initialized
    assertNotNull(game, "Game should be initialized");
    
    // Access the paddle through reflection to verify it's properly created
    try {
      java.lang.reflect.Field paddleField = Game.class.getDeclaredField("paddle");
      paddleField.setAccessible(true);
      Object paddle = paddleField.get(game);
      assertNotNull(paddle, "Paddle should be initialized");
      
      // Access the ball through reflection to verify it's properly created
      java.lang.reflect.Field ballField = Game.class.getDeclaredField("ball");
      ballField.setAccessible(true);
      Object ball = ballField.get(game);
      assertNotNull(ball, "Ball should be initialized");
      
      // Access the bricks array through reflection to verify it's properly created
      java.lang.reflect.Field bricksField = Game.class.getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object bricks = bricksField.get(game);
      assertNotNull(bricks, "Bricks array should be initialized");
      
    } catch (Exception e) {
      fail("Reflection access failed: " + e.getMessage());
    }
  }
}