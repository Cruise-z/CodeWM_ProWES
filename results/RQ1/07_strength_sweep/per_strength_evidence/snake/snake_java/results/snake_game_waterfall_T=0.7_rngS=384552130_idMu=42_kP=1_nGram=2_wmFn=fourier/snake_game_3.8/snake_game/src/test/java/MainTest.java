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
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the main class can be instantiated and the game starts without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions. It's a basic smoke test.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call start() here because it would launch the UI, which is not testable
      // in a headless environment. Instead, we verify the object creation works.
    });
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * Specifically, tests that a snake can move and that collision detection works.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a snake
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    assertEquals(3, snake.body.size()); // Initial snake length
    
    // Store initial head position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move the snake
    snake.move();
    
    // Verify head moved correctly
    assertEquals(initialHeadX + 25, snake.getHeadX()); // Moving right
    assertEquals(initialHeadY, snake.getHeadY());
    
    // Create a map
    Map map = new Map();
    
    // Verify no collision initially
    assertFalse(map.checkCollision(snake));
    
    // Move snake into a position where it would collide with boundary
    // Move left to get near left boundary
    snake.setDirection(Snake.Direction.LEFT);
    snake.move(); // This should put snake at x=0
    snake.move(); // This should put snake at x=-25 (off screen)
    
    // Now it should collide
    assertTrue(map.checkCollision(snake));
  }
}