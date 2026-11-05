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
    // Since Main is a simple bootstrap class, we mainly test that it doesn't throw exceptions
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main should start without throwing exceptions");
  }

  /**
   * Test basic core logic by creating a Game instance and verifying its initialization.
   * This checks one small core rule: Game properly initializes its components.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the game components are initialized
    assertNotNull(game, "Game should be initialized");
    
    // Note: We cannot directly access private fields from outside the class,
    // but we can test indirectly through the public methods or by checking
    // that the game doesn't throw exceptions during initialization
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should not throw exceptions after initialization");
  }
}