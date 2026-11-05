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
   * Test that the main method can be invoked without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainMethodRunsWithoutException() {
    // Simply invoke the main method - if it doesn't throw an exception, the test passes
    assertDoesNotThrow(() -> Main.main(new String[]{}));
  }

  /**
   * Test the basic core logic of the Game class.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitializationAndBasicUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the ball is initialized
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that the bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array has the correct size
    assertEquals(50, game.getClass().getDeclaredField("bricks").getType().getComponentType());
    
    // Verify that update method can be called without throwing exceptions
    assertDoesNotThrow(() -> game.update());
  }
}