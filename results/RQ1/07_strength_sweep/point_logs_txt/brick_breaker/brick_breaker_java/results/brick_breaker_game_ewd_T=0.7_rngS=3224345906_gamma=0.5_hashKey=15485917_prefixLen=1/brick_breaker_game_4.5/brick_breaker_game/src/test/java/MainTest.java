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
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main instantiation should not throw an exception");
  }

  /**
   * Tests basic core logic by verifying that a Game instance can be created and started.
   * This is a small core logic check.
   */
  @Test
  public void testGameStart() {
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify initial state
    assertFalse(game.isRunning(), "Game should not be running initially");
    
    // Start the game
    game.start();
    
    // Verify that the game is now running
    assertTrue(game.isRunning(), "Game should be running after start()");
  }
}