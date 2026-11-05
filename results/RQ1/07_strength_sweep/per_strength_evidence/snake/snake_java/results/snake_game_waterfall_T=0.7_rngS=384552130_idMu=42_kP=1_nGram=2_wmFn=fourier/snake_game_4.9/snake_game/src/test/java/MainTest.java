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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake Game.
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game can be started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test mainly checks that we can instantiate and start the game
    // without throwing exceptions, ensuring basic wiring works.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call start() here because it would launch the UI,
      // but we verify the object creation succeeds.
    }, "Game instantiation should not throw exceptions");
  }

  /**
   * Tests a small core rule: snake movement logic.
   * Specifically tests that the snake moves correctly in a given direction.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Store initial position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify the snake moved correctly
    assertEquals(initialHeadX + 25, snake.getHeadX(), "Snake should move right by 25 units");
    assertEquals(initialHeadY, snake.getHeadY(), "Snake Y position should remain unchanged when moving right");
    
    // Move the snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    
    // Verify the snake moved correctly
    assertEquals(initialHeadX + 25, snake.getHeadX(), "Snake X position should remain unchanged when moving down");
    assertEquals(initialHeadY + 25, snake.getHeadY(), "Snake should move down by 25 units");
  }
}