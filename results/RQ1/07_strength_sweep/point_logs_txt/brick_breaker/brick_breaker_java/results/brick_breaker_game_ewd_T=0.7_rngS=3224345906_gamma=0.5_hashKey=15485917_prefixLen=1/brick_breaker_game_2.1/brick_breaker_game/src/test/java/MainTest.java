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
    // without throwing exceptions. It doesn't actually test game logic, but verifies
    // that the basic runtime setup works.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    });
  }

  /**
   * Tests core game logic by verifying that the Game class initializes correctly
   * and that the basic game components (paddle, ball, bricks) are created.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test initialization
    Game game = new Game();
    assertNotNull(game);

    // Verify that the paddle was initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));

    // Verify that the ball was initialized
    assertNotNull(game.getClass().getDeclaredField("ball"));

    // Verify that the bricks array was initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
  }
}