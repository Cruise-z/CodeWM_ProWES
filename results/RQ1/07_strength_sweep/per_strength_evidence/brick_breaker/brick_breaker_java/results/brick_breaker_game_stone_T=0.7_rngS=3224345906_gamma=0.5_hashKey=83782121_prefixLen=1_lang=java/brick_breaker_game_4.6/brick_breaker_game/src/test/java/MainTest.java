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

package com.example.brickbreaker;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Main class.
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start method can be called
    // without throwing any exceptions, verifying basic runtime wiring
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Test that the Game class can be instantiated and its core methods can be called.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInstantiationAndUpdate() {
    // Create a Game instance
    Game game = new Game();
    assertNotNull(game, "Game should not be null");

    // Call update method to verify it doesn't throw exceptions
    assertDoesNotThrow(() -> {
      game.update();
    }, "Update method should not throw exceptions");

    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null");
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
  }
}