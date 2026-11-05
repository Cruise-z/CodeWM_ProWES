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
    
    // Initial position should be at (300, 300) since starting x is 12*25=300
    assertEquals(300, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
    
    // Move snake up
    snake.setDirection(Direction.UP);
    snake.move();
    assertEquals(300, snake.getHeadX());
    assertEquals(275, snake.getHeadY());
    
    // Move snake left
    snake.setDirection(Direction.LEFT);
    snake.move();
    assertEquals(275, snake.getHeadX());
    assertEquals(275, snake.getHeadY());
    
    // Move snake down
    snake.setDirection(Direction.DOWN);
    snake.move();
    assertEquals(275, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
    
    // Move snake right
    snake.setDirection(Direction.RIGHT);
    snake.move();
    assertEquals(300, snake.getHeadX());
    assertEquals(300, snake.getHeadY());
  }

  /**
   * Tests that the snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialLength = snake.getSize();
    
    // Grow the snake
    snake.grow();
    
    // Length should increase by 1
    assertEquals(initialLength + 1, snake.getSize());
  }

  /**
   * Tests food generation and consumption.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    Map map = new Map();
    Food food = new Food();
    
    // Generate new food
    food.generate(map);
    
    // Food should have valid coordinates within the map
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
    assertTrue(food.getX() < map.getWidth());
    assertTrue(food.getY() < map.getHeight());
    
    // Simulate snake eating the food
    Snake snake = new Snake();
    boolean eaten = food.isEaten(snake.getHeadX(), snake.getHeadY());
    
    // Food should not be eaten by snake at initial position
    assertFalse(eaten);
  }

  /**
   * Tests map collision detection.
   */
  @Test
  public void testMapCollisionDetection() {
    Map map = new Map();
    Snake snake = new Snake();
    
    // Snake should not collide initially
    assertFalse(map.checkCollision(snake));
    
    // Move snake outside bounds
    snake.setDirection(Direction.LEFT);
    // Move snake left 13 times to go out of bounds
    for (int i = 0; i < 13; i++) {
      snake.move();
    }
    
    // Snake should now collide with left boundary
    assertTrue(map.checkCollision(snake));
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoreFunctionality() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getPoints());
    
    // Increase score
    score.increase();
    assertEquals(1, score.getPoints());
    
    score.increase();
    assertEquals(2, score.getPoints());
  }
}