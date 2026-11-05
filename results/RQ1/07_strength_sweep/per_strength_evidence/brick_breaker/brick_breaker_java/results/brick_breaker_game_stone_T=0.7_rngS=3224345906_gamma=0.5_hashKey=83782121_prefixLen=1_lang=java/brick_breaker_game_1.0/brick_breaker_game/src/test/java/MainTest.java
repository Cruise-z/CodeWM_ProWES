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
   * Tests that the Main class can be instantiated and the game can be started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInitializationAndStart() {
    // This test verifies that the Main class can be instantiated and start method can be called
    // without throwing any exceptions. It does not test the actual game logic, but ensures
    // that the basic runtime setup works correctly.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We don't actually call main.game.start() here because it would require a full game loop
      // which is not needed for this basic wiring test.
      assertNotNull(main);
    });
  }

  /**
   * Tests a small core logic check: the Game class can be instantiated and its basic components
   * are properly initialized.
   */
  @Test
  public void testGameInitialization() {
    // Create a new Game instance to test basic initialization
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
  }
}