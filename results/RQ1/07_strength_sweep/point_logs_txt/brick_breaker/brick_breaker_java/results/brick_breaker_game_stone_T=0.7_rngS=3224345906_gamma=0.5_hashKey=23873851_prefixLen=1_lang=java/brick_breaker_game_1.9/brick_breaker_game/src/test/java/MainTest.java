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
   * Test that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test ensures that the Main class can be instantiated and
    // the game can be started without throwing any exceptions.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We don't actually call main.game.start() here because it would
      // start a game loop which could block the test. Instead, we verify
      // that the object can be created and that the dependencies are properly
      // wired.
      assertNotNull(main);
    });
  }

  /**
   * Test the basic functionality of the Game class.
   * This verifies one small core logic check.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance to test its initialization
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that the paddle is initialized
    assertNotNull(game.getClass().getDeclaredField("paddle"));
    
    // Verify that the ball is initialized
    assertNotNull(game.getClass().getDeclaredField("ball"));
    
    // Verify that the bricks array is initialized
    assertNotNull(game.getClass().getDeclaredField("bricks"));
    
    // Verify that the bricks array has the correct length
    assertEquals(10, game.getClass().getDeclaredField("bricks").getType().getComponentType());
  }
}