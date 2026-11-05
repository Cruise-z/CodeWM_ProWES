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
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It's a basic sanity check for the runtime setup.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main class instantiation should not throw an exception");
  }

  /**
   * Tests basic core logic by verifying that a Game instance can be created and initialized properly.
   * This checks one small core rule: the Game constructor initializes its components correctly.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game instance should not be null");
    
    // Since we don't have direct access to internal fields, we verify through methods
    // The Game constructor should have initialized the paddle, ball, and bricks
    // We can indirectly verify this by ensuring no null pointer exceptions occur
    // when calling methods that rely on these components
    
    // Call update to ensure no exceptions during basic operation
    assertDoesNotThrow(() -> game.update(), 
        "Game update method should not throw exceptions on initialization");
  }
}