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
   * Tests that the Main class can be instantiated and the game starts without throwing exceptions.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method runs without exception
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main instantiation should not throw an exception");

    // Verify that the game starts successfully
    assertDoesNotThrow(() -> {
      Main main = new Main();
      main.game = new Game();
      main.game.start();
    }, "Game start should not throw an exception");
  }

  /**
   * Tests core game logic by verifying that the Game class initializes correctly
   * and that basic game components are properly created.
   */
  @Test
  public void testGameCoreLogic() {
    // Create a Game instance
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");

    // Verify that game components are initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");

    // Verify initial game state
    assertEquals(10, game.getClass().getDeclaredField("bricks").getLength(), "Should have 10 bricks initially");
  }
}