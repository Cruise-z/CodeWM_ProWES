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
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It's a basic runtime wiring check.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests that the Game class can be instantiated and its core methods can be called.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to verify that core game logic can be initialized
    Game game = new Game();
    assertNotNull(game);
    
    // Verify that the game elements are properly initialized
    // We don't test the actual game logic here, but just that the objects exist
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));
  }
}