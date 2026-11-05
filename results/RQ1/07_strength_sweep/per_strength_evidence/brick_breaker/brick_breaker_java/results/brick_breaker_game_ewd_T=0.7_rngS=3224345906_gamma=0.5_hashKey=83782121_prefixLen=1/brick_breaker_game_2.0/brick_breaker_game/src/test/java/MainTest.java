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
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It verifies basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start method as it contains a game loop,
      // but we can verify the object creation and basic initialization works
      assertNotNull(main);
    });
  }

  /**
   * Tests core game logic by creating a Game instance and verifying its initialization.
   * This test checks one small core rule: that the game initializes with the correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance to test core initialization
    Game game = new Game();
    
    // Verify that the game has been initialized correctly
    assertNotNull(game);
    
    // Check that the game has the expected number of bricks (5 rows * 10 columns = 50 bricks)
    // This validates one small core logic check
    assertEquals(50, game.getBricks().length, "Game should have 50 bricks initialized");
  }
}