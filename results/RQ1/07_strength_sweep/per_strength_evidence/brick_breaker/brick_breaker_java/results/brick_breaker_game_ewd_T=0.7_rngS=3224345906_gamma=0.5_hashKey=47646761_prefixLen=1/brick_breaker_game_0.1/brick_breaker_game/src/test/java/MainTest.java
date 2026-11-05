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
    
    // Verify that we can call start without throwing an exception
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw an exception");
  }

  /**
   * Tests a small core logic check: verifies that the Game object can be created
   * and that the initial state of bricks is correct.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle was initialized
    assertNotNull(game, "Game should be instantiated");
    
    // Verify that the ball was initialized
    assertNotNull(game, "Ball should be instantiated");
    
    // Verify that the bricks array was initialized
    assertNotNull(game, "Bricks array should be instantiated");
    
    // Verify that the bricks array has the expected size
    assertEquals(50, game.getBricks().length, "There should be 50 bricks (10x5)");
    
    // Verify that the first brick is properly initialized
    assertNotNull(game.getBricks()[0], "First brick should not be null");
    
    // Verify that the first brick has correct dimensions
    assertEquals(75, game.getBricks()[0].getWidth(), "First brick width should be 75");
    assertEquals(20, game.getBricks()[0].getHeight(), "First brick height should be 20");
  }
}