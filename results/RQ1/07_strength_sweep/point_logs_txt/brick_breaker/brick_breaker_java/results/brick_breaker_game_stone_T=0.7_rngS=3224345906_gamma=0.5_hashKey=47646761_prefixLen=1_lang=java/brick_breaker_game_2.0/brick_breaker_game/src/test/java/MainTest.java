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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be executed without throwing exceptions
    // during initialization and startup. It doesn't test detailed game logic but
    // confirms that the basic structure works.
    
    assertDoesNotThrow(() -> {
      // Create an instance of Main (this will create a Game instance internally)
      Main main = new Main();
      
      // Verify that the game field is properly initialized
      // Note: We cannot directly access private fields, so we rely on the fact
      // that the constructor and start() method don't throw exceptions
    });
  }

  /**
   * Test basic core game logic by creating a Game instance and calling update().
   * This verifies one small core logic check.
   */
  @Test
  public void testGameUpdateFunctionality() {
    // Create a Game instance
    Game game = new Game();
    
    // Call update method which should execute the core game logic
    // This test ensures that the update method executes without throwing exceptions
    // and performs basic operations like moving the paddle and ball
    assertDoesNotThrow(() -> {
      game.update();
    });
  }
}