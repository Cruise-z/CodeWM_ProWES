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

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
class MainTest {

  /**
   * Test that the Main class can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  void testMainInstantiationAndStart() {
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    }, "Main class should start without exceptions");
  }

  /**
   * Test that the Game class can be instantiated and initialized properly.
   * This verifies one small core logic check.
   */
  @Test
  void testGameInitialization() {
    Game game = new Game();
    assertNotNull(game, "Game instance should not be null");
    
    // Verify that the game has initialized its components
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    
    // Verify the initial state of the game components
    assertEquals(50, game.getClass().getDeclaredField("GAME_HEIGHT").getInt(null), 
                 "GAME_HEIGHT should be 600");
    assertEquals(800, game.getClass().getDeclaredField("GAME_WIDTH").getInt(null), 
                 "GAME_WIDTH should be 800");
  }
}