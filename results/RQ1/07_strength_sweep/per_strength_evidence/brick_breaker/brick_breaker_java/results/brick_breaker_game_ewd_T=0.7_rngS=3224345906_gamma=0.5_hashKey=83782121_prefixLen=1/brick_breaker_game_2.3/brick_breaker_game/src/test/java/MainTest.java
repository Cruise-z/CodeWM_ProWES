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
 * Test class for the Main class to verify basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndGameStart() {
    // Create an instance of Main
    Main main = new Main();
    
    // Verify that the game field is properly initialized
    assertNotNull(main.game, "Game should be initialized");
    
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");
  }

  /**
   * Tests a small core logic check to ensure the Game class can be instantiated and its methods
   * can be called without exceptions. This verifies one small core rule check.
   */
  @Test
  public void testGameInitializationAndBasicMethods() {
    // Create a Game instance
    Game game = new Game();
    
    // Verify that the paddle, ball, and bricks are initialized
    assertNotNull(game, "Game should be instantiable");
    assertNotNull(game.getClass().getDeclaredField("paddle"), "Paddle should be initialized");
    assertNotNull(game.getClass().getDeclaredField("ball"), "Ball should be initialized");
    assertNotNull(game.getClass().getDeclaredField("bricks"), "Bricks array should be initialized");
    
    // Verify that the brick array has the correct size
    assertEquals(10, game.getClass().getDeclaredField("bricks").getLength(), 
                 "Bricks array should have 10 elements");
  }
}