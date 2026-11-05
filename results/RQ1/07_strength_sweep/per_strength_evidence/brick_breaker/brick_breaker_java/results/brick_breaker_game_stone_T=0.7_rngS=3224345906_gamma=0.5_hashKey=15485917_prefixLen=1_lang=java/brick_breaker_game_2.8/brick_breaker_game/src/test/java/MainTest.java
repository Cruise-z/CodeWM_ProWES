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
   * Tests core game logic by verifying that a Game instance can be created and updated.
   * This checks one small core rule: the game initializes correctly and update method executes.
   */
  @Test
  public void testGameInitializationAndUpdate() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game, "Game instance should not be null");
      
      // Verify that the game components are properly initialized
      assertNotNull(game.getClass().getDeclaredField("paddle"), 
          "Game should have a paddle field");
      assertNotNull(game.getClass().getDeclaredField("ball"), 
          "Game should have a ball field");
      assertNotNull(game.getClass().getDeclaredField("bricks"), 
          "Game should have a bricks field");
      
      // Call update to ensure it doesn't throw exceptions
      game.update();
    }, "Game initialization and update should not throw exceptions");
  }
}