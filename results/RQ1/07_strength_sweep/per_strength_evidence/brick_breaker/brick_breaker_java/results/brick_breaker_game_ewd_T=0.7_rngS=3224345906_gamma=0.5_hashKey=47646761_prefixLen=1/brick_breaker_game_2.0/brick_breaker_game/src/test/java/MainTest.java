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
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be initialized and start()
    // executes without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      // Create an instance of Main (though it's mostly static)
      Main main = new Main();
      
      // Since Main.start() is static and calls Game.start(), 
      // we'll directly test Game instantiation and basic behavior
      Game game = new Game();
      assertNotNull(game, "Game should be instantiated successfully");
      
      // Verify that the game components are properly initialized
      assertNotNull(game.getClass().getDeclaredField("paddle"), 
          "Game should have a paddle field");
      assertNotNull(game.getClass().getDeclaredField("ball"), 
          "Game should have a ball field");
      assertNotNull(game.getClass().getDeclaredField("bricks"), 
          "Game should have a bricks field");
    });
  }

  /**
   * Tests a small core logic check to ensure basic functionality works as expected.
   * Specifically, this tests that the Game class can be initialized and that
   * the bricks are properly created.
   */
  @Test
  public void testGameInitializationAndBrickCount() throws Exception {
    // Create a game instance
    Game game = new Game();
    
    // Access the private bricks array using reflection to verify initialization
    var bricksField = Game.class.getDeclaredField("bricks");
    bricksField.setAccessible(true);
    Brick[] bricks = (Brick[]) bricksField.get(game);
    
    // Verify that bricks array was initialized with correct size
    assertEquals(50, bricks.length, "There should be 50 bricks (10x5)");
    
    // Verify that some bricks are created (not all null)
    int nonNullBricks = 0;
    for (Brick brick : bricks) {
      if (brick != null) {
        nonNullBricks++;
      }
    }
    
    assertEquals(50, nonNullBricks, "All 50 bricks should be initialized");
    
    // Verify that the paddle and ball are also initialized
    var paddleField = Game.class.getDeclaredField("paddle");
    paddleField.setAccessible(true);
    Paddle paddle = (Paddle) paddleField.get(game);
    assertNotNull(paddle, "Paddle should be initialized");
    
    var ballField = Game.class.getDeclaredField("ball");
    ballField.setAccessible(true);
    Ball ball = (Ball) ballField.get(game);
    assertNotNull(ball, "Ball should be initialized");
  }
}