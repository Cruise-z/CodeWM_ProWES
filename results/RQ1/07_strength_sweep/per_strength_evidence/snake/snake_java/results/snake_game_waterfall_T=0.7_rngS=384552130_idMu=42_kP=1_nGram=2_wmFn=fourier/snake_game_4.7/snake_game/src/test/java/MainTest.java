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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify that Main class can be loaded and main method can be called
    // without throwing exceptions. The actual game execution is tested
    // through the Game class tests below.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests core snake movement functionality.
   * Verifies that the snake moves correctly in each direction.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    
    // Initial position should be at (300, 300) for a snake starting at (12*25, 12*25)
    assertEquals(300, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
    
    // Test moving UP
    snake.setDirection(Direction.UP);
    snake.move();
    assertEquals(300, snake.getHeadX());
    assertEquals(275, snake.getHeadY());
    
    // Test moving LEFT
    snake.setDirection(Direction.LEFT);
    snake.move();
    assertEquals(275, snake.getHeadX());
    assertEquals(275, snake.getHeadY());
    
    // Test moving DOWN
    snake.setDirection(Direction.DOWN);
    snake.move();
    assertEquals(275, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
    
    // Test moving RIGHT
    snake.setDirection(Direction.RIGHT);
    snake.move();
    assertEquals(300, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
  }

  /**
   * Tests that the snake grows when instructed.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialSize = snake.getSize();
    
    // Grow the snake
    snake.grow();
    
    // Size should increase by 1
    assertEquals(initialSize + 1, snake.getSize());
  }

  /**
   * Tests food generation logic.
   * Ensures food is generated within valid map bounds.
   */
  @Test
  public void testFoodGeneration() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate food multiple times to check bounds
    for (int i = 0; i < 100; i++) {
      food.generate(map);
      int x = food.getX();
      int y = food.getY();
      
      // Food should be within map bounds
      assertTrue(x >= 0 && x < map.getWidth(), "Food x coordinate out of bounds");
      assertTrue(y >= 0 && y < map.getHeight(), "Food y coordinate out of bounds");
      
      // Food coordinates should be multiples of UNIT_SIZE
      assertEquals(0, x % 25, "Food x coordinate should be multiple of unit size");
      assertEquals(0, y % 25, "Food y coordinate should be multiple of unit size");
    }
  }

  /**
   * Tests collision detection with map boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Move snake outside of bounds
    snake.setDirection(Direction.LEFT);
    // Move left 13 times to get out of bounds
    for (int i = 0; i < 13; i++) {
      snake.move();
    }
    
    // Should collide with left boundary
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests self-collision detection.
   */
  @Test
  public void testSelfCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Make snake turn back on itself to cause collision
    // This requires direct manipulation to simulate a self collision,
    // which normally wouldn't happen with normal gameplay.
    // So we manually test the collision method.
    
    // Get snake head
    int headX = snake.getHeadX();
    int headY = snake.getHeadY();
    
    // Manually add a segment that will overlap with head
    snake.body.add(1, new java.awt.Point(headX, headY));
    
    // This should now detect collision with itself
    assertTrue(snake.isCollidingWithSelf());
  }

  /**
   * Tests scoring mechanism.
   */
  @Test
  public void testScoring() {
    Score score = new Score();
    
    // Initial score should be zero
    assertEquals(0, score.getPoints());
    
    // Increase score
    score.increase();
    assertEquals(1, score.getPoints());
    
    // Increase again
    score.increase();
    assertEquals(2, score.getPoints());
  }
}