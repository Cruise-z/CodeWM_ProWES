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
   * Tests that the main class can be instantiated and the game can be started without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameStartsSuccessfully() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions. It's a basic smoke test.
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't actually call start() here because it would launch the UI,
      // but we verify the object creation succeeds
    });
  }

  /**
   * Tests a small core rule: snake movement logic.
   * Specifically, tests that the snake moves correctly in each direction.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Store initial positions
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // Verify snake moved up
    assertEquals(initialHeadX, snake.getHeadX(), "X coordinate should remain unchanged when moving up");
    assertEquals(initialHeadY - Snake.UNIT_SIZE, snake.getHeadY(), "Y coordinate should decrease when moving up");
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    
    // Verify snake moved down
    assertEquals(initialHeadX, snake.getHeadX(), "X coordinate should remain unchanged when moving down");
    assertEquals(initialHeadY + Snake.UNIT_SIZE, snake.getHeadY(), "Y coordinate should increase when moving down");
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    
    // Verify snake moved left
    assertEquals(initialHeadX - Snake.UNIT_SIZE, snake.getHeadX(), "X coordinate should decrease when moving left");
    assertEquals(initialHeadY, snake.getHeadY(), "Y coordinate should remain unchanged when moving left");
    
    // Reset to initial position
    snake = new Snake();
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify snake moved right
    assertEquals(initialHeadX + Snake.UNIT_SIZE, snake.getHeadX(), "X coordinate should increase when moving right");
    assertEquals(initialHeadY, snake.getHeadY(), "Y coordinate should remain unchanged when moving right");
  }
}