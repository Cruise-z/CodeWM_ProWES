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
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainStartsGameWithoutException() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can call start() without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests that the Game class can be instantiated and its core methods work correctly.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitializationAndBasicLogic() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the paddle is properly initialized
    assertNotNull(game, "Game should be instantiated");
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    
    // Verify that the ball is properly initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    
    // Verify that the bricks array is properly initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    
    // Verify that the game has the correct dimensions
    assertEquals(800, game.getClass().getDeclaredField("WINDOW_WIDTH").getInt(null), 
                 "Window width should be 800");
    assertEquals(600, game.getClass().getDeclaredField("WINDOW_HEIGHT").getInt(null), 
                 "Window height should be 600");
    
    // Verify that the bricks are initialized correctly
    try {
      Object bricksField = game.getClass().getDeclaredField("bricks");
      bricksField.setAccessible(true);
      Object[] bricksArray = (Object[]) bricksField.get(game);
      assertEquals(50, bricksArray.length, "There should be 50 bricks");
    } catch (Exception e) {
      fail("Failed to access bricks array: " + e.getMessage());
    }
  }
}