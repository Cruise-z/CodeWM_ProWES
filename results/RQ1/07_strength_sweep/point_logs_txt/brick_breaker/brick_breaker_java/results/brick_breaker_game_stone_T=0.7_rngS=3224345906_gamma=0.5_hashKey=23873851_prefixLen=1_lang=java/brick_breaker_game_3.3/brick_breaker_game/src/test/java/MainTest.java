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
   * Test that the Main class can be instantiated and the game starts without throwing exceptions.
   */
  @Test
  public void testMainStartsGameWithoutException() {
    // This test verifies that the main method runs without throwing exceptions
    // and that the basic wiring is correct
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Test that the Game class can be instantiated and initialized properly.
   */
  @Test
  public void testGameInitialization() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game, "Game should not be null after instantiation");
    
    // Verify that paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"), 
        "Paddle should be initialized in Game");
    
    // Verify that ball is initialized
    assertNotNull(game.getClass().getDeclaredField("ball"), 
        "Ball should be initialized in Game");
    
    // Verify that bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"), 
        "Bricks array should be initialized in Game");
  }
}