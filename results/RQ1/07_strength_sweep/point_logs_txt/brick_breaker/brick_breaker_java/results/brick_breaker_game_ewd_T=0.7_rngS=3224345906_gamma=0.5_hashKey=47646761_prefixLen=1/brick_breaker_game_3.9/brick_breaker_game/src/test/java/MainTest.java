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
 * Test class for the Main class to verify basic runtime wiring and a small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game starts without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainStartsGame() {
    // This test mainly verifies that the program can start and run without throwing
    // exceptions during the initialization and startup process.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests core game logic by creating a Game instance and verifying its initialization.
   * This includes checking that the game objects are properly created and initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game has been initialized correctly
    assertNotNull(game, "Game should not be null after instantiation");
    
    // Verify that the paddle is initialized
    // Note: We cannot directly access private members, so we rely on the public methods
    // to indirectly verify initialization
    assertDoesNotThrow(() -> {
      game.update(); // This should not throw any exceptions
    }, "Game update should not throw exceptions after initialization");
  }
}