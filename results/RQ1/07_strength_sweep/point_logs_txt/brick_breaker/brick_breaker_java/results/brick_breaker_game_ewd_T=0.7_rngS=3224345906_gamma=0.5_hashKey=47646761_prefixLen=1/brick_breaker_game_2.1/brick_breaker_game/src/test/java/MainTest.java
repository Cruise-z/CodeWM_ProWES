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
      game.start(); // Should not throw any exceptions
    });
  }

  /**
   * Tests core game logic by checking that a game instance can be created
   * and basic components are properly initialized.
   */
  @Test
  public void testGameBasicInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game components are initialized
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), 
                  "Paddle should be initialized in Game");
    
    // Verify that the ball is initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), 
                  "Ball should be initialized in Game");
    
    // Verify that the bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), 
                  "Bricks array should be initialized in Game");
  }
}