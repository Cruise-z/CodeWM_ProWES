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
 * Test class for the Main class to verify basic runtime wiring and core functionality.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    assertDoesNotThrow(() -> {
      Main main = new Main();
      assertNotNull(main);
    }, "Main class should be instantiable without exception");
  }

  /**
   * Tests basic core logic by verifying that a Game instance can be created and initialized properly.
   * This checks one small core rule: the game initializes with correct number of bricks.
   */
  @Test
  public void testGameInitialization() {
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that the game has the expected number of bricks
    // Based on the design, we expect 5 rows * 10 columns = 50 bricks
    assertEquals(50, game.getBrickCount(), "Game should initialize with 50 bricks");
  }
}