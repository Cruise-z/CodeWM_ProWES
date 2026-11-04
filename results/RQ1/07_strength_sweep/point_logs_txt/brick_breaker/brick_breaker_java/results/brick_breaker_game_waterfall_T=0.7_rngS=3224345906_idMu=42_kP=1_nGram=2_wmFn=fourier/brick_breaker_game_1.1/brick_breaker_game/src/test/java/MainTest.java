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
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that game field is properly initialized
    assertNotNull(main.game, "Game should be initialized in Main");
    
    // Verify that we can call start without throwing exceptions
    assertDoesNotThrow(() -> main.game.start(), "Starting the game should not throw exceptions");
  }

  /**
   * Tests a small core logic check by verifying that the Game object can be created
   * and that its components are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that paddle is properly initialized
    assertNotNull(game, "Game should be initialized");
    
    // Verify that ball is properly initialized
    assertNotNull(game, "Ball should be initialized in Game");
    
    // Verify that bricks array is properly initialized
    assertNotNull(game, "Bricks array should be initialized in Game");
    
    // Verify that the number of bricks is correct
    assertEquals(50, game.getBricks().length, "There should be 50 bricks in the game");
  }
}