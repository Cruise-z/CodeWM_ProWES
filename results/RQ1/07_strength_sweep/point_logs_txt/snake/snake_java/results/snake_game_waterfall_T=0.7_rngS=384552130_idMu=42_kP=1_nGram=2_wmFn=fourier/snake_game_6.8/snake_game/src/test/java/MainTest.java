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
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions. It's a basic smoke test.
    assertDoesNotThrow(() -> {
      Main main = new Main();
      // Note: We're not calling main.main() directly since it would start the GUI
      // Instead, we're just checking that instantiation works
    });
  }

  /**
   * Tests a small core rule: snake movement logic.
   * Specifically, tests that the snake moves correctly in each direction
   * when given a direction change.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake at the origin
    Snake snake = new Snake();
    
    // Store initial positions
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move snake up
    snake.setDirection(Snake.Direction.UP);
    snake.move();
    
    // After moving up, head Y should decrease
    assertEquals(initialHeadY - Snake.UNIT_SIZE, snake.getHeadY());
    assertEquals(initialHeadX, snake.getHeadX());
    
    // Move snake left
    snake.setDirection(Snake.Direction.LEFT);
    snake.move();
    
    // After moving left, head X should decrease
    assertEquals(initialHeadY - Snake.UNIT_SIZE, snake.getHeadY());
    assertEquals(initialHeadX - Snake.UNIT_SIZE, snake.getHeadX());
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    
    // After moving down, head Y should increase
    assertEquals(initialHeadY, snake.getHeadY());
    assertEquals(initialHeadX - Snake.UNIT_SIZE, snake.getHeadX());
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // After moving right, head X should increase
    assertEquals(initialHeadY, snake.getHeadY());
    assertEquals(initialHeadX, snake.getHeadX());
  }

  /**
   * Tests food generation logic.
   * Ensures food can be generated and the position is within valid bounds.
   */
  @Test
  public void testFoodGeneration() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate food multiple times to check bounds
    for (int i = 0; i < 100; i++) {
      food.generate(map);
      
      // Food position should be within map bounds
      assertTrue(food.getX() >= 0);
      assertTrue(food.getY() >= 0);
      assertTrue(food.getX() < map.getWidth());
      assertTrue(food.getY() < map.getHeight());
      
      // Food position should be aligned to unit size
      assertEquals(0, food.getX() % Food.UNIT_SIZE);
      assertEquals(0, food.getY() % Food.UNIT_SIZE);
    }
  }

  /**
   * Tests collision detection with map boundaries.
   * Ensures snake correctly detects when it hits the boundary.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside the top boundary
    snake.setDirection(Snake.Direction.UP);
    // Move the snake head beyond the top boundary
    for (int i = 0; i < 100; i++) {
      snake.move();
    }
    
    // Snake should now be out of bounds
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests score increment functionality.
   * Ensures score increases properly when called.
   */
  @Test
  public void testScoreIncrease() {
    Score score = new Score();
    int initialScore = score.getValue();
    
    // Increase score
    score.increase();
    
    // Score should have increased by 1
    assertEquals(initialScore + 1, score.getValue());
    
    // Increase again
    score.increase();
    
    // Score should have increased by another 1
    assertEquals(initialScore + 2, score.getValue());
  }
}