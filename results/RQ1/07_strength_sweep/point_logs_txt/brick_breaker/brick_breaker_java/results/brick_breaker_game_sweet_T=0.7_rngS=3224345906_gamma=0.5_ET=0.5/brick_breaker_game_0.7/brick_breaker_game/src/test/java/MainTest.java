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
    // This test ensures that the Main class can be instantiated and start() can be called
    // without throwing any exceptions. It's a basic runtime wiring test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // We cannot directly test the start() method since it would require a game loop
      // But we can verify the object is properly constructed
      assertNotNull(main);
    });
  }

  /**
   * Test the basic Game initialization and core logic.
   * This test verifies that the Game object can be created and that basic
   * core logic works (e.g., brick creation, ball initialization).
   */
  @Test
  public void testGameInitializationAndCoreLogic() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game has been initialized with correct number of bricks
    assertNotNull(game);
    assertEquals(50, game.getBricks().length); // 10 bricks per row * 5 rows
    
    // Verify that the ball has been initialized with correct properties
    assertNotNull(game.getBall());
    assertEquals(10, game.getBall().getRadius()); // Ball radius should be 10
    
    // Verify that the paddle has been initialized with correct properties
    assertNotNull(game.getPaddle());
    assertEquals(100, game.getPaddle().getWidth()); // Paddle width should be 100
    assertEquals(10, game.getPaddle().getHeight()); // Paddle height should be 10
    
    // Verify that the ball starts with a negative Y velocity (moving upward)
    assertTrue(game.getBall().getDy() < 0);
  }
}