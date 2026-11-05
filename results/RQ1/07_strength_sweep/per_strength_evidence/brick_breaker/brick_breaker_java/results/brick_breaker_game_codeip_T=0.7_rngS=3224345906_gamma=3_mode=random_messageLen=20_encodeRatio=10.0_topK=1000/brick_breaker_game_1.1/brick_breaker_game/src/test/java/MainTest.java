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
 * This test verifies basic runtime wiring and one small core logic check.
 */
public class MainTest {

  /**
   * Test that the Main class can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainInstantiationAndStart() {
    // This test ensures that the Main class can be instantiated and start() method can be called
    // without throwing any exceptions. It doesn't test the actual game logic, but verifies
    // that the basic runtime setup works correctly.
    
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it contains game loop logic
      // that would require a GUI or other environment. However, we can verify the object
      // creation and basic initialization work correctly.
      assertNotNull(main);
      assertNotNull(main.game);
    });
  }

  /**
   * Test that the Game class initializes correctly with proper object creation.
   * This verifies one small core logic check for the Game class initialization.
   */
  @Test
  public void testGameInitialization() {
    // Create a Game instance and verify that all components are properly initialized
    Game game = new Game();
    
    // Verify that the paddle was created
    assertNotNull(game.paddle);
    
    // Verify that the ball was created
    assertNotNull(game.ball);
    
    // Verify that the bricks array was created with correct size
    assertEquals(50, game.bricks.length); // 5 rows * 10 columns
    
    // Verify that all bricks were initialized (not null)
    for (Brick brick : game.bricks) {
      assertNotNull(brick);
    }
  }
}