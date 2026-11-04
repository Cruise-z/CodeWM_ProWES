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
    // Since Main is a simple entry point that creates a Game instance and calls start(),
    // we can verify that it doesn't throw any exceptions during execution.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main should start without throwing exceptions");
  }

  /**
   * Test basic core logic by creating a Game instance and calling update().
   * This verifies one small core rule check - that the game logic executes without errors.
   */
  @Test
  public void testGameUpdateExecution() {
    // Create a Game instance
    Game game = new Game();
    
    // Call update() method which contains core game logic
    assertDoesNotThrow(() -> {
      game.update();
    }, "Game update should execute without throwing exceptions");
  }
}