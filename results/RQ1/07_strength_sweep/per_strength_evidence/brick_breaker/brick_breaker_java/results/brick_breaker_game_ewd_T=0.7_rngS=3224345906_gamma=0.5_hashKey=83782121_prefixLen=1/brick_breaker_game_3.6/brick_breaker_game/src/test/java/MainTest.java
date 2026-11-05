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
   * Test that the Main class can be instantiated and the game starts without exceptions.
   */
  @Test
  public void testMainClassInstantiationAndGameStart() {
    // This test verifies that the Main class can be instantiated
    // and that the game starts successfully without throwing exceptions
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main.game, "Game instance should not be null after instantiation");
    });
  }

  /**
   * Test that the Game class can be instantiated and basic game components are initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test initialization
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game instance should not be null");
    
    // Since we're testing core logic, we verify that the basic setup works
    // by checking that we can call methods that should not throw exceptions
    assertDoesNotThrow(() -> {
      // Call methods that should not fail on initialization
      game.update(); // Should not throw any exceptions
    });
  }
}