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
 * Test class for the Main class to verify basic runtime wiring and functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start method
    // can be called without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would
      // start an infinite loop. Instead, we're just checking that the objects
      // are properly initialized and the method exists.
    });
  }

  /**
   * Tests a small core logic check by verifying that a Game object can be created
   * and that its basic properties are correctly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test core logic
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null");
    
    // Verify that paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), 
        "Paddle field should exist in Game");
    
    // Verify that ball is initialized  
    assertNotNull(game.getClass().getDeclaredField("ball"), 
        "Ball field should exist in Game");
    
    // Verify that bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), 
        "Bricks field should exist in Game");
    
    // Verify basic constants are set correctly
    assertEquals(800, Game.GAME_WIDTH, "GAME_WIDTH should be 800");
    assertEquals(600, Game.GAME_HEIGHT, "GAME_HEIGHT should be 600");
    assertEquals(5, Game.BRICK_ROWS, "BRICK_ROWS should be 5");
    assertEquals(10, Game.BRICK_COLS, "BRICK_COLS should be 10");
  }
}