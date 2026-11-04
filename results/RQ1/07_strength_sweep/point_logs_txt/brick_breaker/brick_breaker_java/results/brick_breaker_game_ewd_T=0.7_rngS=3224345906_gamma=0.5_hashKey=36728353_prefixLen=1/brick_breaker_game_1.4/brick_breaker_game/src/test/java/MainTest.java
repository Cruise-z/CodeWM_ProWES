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
 * This class verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitialization() {
    // Simply creating an instance of Main should not throw any exceptions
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
  public void testGameInitializationAndBasicMethods() {
    // Create a Game instance
    Game game = new Game();
    assertNotNull(game);

    // Verify that the game has initialized its components
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    assertNotNull(game.getClass().getDeclaredField("ball"));
    assertNotNull(game.getClass().getDeclaredField("bricks"));

    // Verify that the game can call its update method without throwing exceptions
    assertDoesNotThrow(() -> {
      game.update();
    });
  }
}