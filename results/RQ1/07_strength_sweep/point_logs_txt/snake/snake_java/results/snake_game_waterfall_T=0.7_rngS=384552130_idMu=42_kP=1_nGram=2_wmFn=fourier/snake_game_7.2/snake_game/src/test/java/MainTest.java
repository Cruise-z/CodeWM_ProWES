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
   * Tests that the main class can be instantiated and run without throwing exceptions.
   * This ensures basic runtime wiring works correctly.
   */
  @Test
  public void testMainClassInstantiation() {
    // Just verify we can instantiate the main class without exception
    assertDoesNotThrow(() -> new Main());
  }

  /**
   * Tests the basic functionality of the Score class.
   * This verifies one small core rule: scoring mechanism.
   */
  @Test
  public void testScoreFunctionality() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    assertEquals(1, score.getValue(), "Score should increment after update");
    
    score.update();
    assertEquals(2, score.getValue(), "Score should increment again after another update");
  }

  /**
   * Tests the basic functionality of the Snake class.
   * This verifies one small core rule: snake movement and growth.
   */
  @Test
  public void testSnakeFunctionality() {
    Snake snake = new Snake();
    
    // Initial length should be 3
    assertEquals(3, snake.getLength(), "Initial snake length should be 3");
    
    // Get initial head position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move snake
    snake.move();
    
    // Head position should have changed based on initial direction ('R')
    assertNotEquals(initialHeadX, snake.getHeadX(), "Head X position should change after moving");
    assertEquals(initialHeadY, snake.getHeadY(), "Head Y position should remain the same after moving right");
    
    // Grow snake
    snake.grow();
    assertEquals(4, snake.getLength(), "Snake length should increase after growing");
    
    // Try to set invalid direction (180-degree turn)
    char originalDirection = snake.getDirection();
    snake.setDirection('D'); // This should be ignored since current direction is 'R'
    assertEquals(originalDirection, snake.getDirection(), "Direction should not change to opposite");
    
    // Try to set valid direction
    snake.setDirection('U'); // This should work
    assertEquals('U', snake.getDirection(), "Direction should change to up");
  }

  /**
   * Tests the basic functionality of the Food class.
   * This verifies one small core rule: food generation and consumption.
   */
  @Test
  public void testFoodFunctionality() {
    int boardWidth = 600;
    int boardHeight = 600;
    int unitSize = 25;
    
    Food food = new Food(boardWidth, boardHeight, unitSize);
    
    // Food should initially be marked as eaten
    assertTrue(food.isEaten(0, 0), "Food should initially be considered eaten");
    
    // Generate new food
    food.generate();
    
    // Food should now be available
    assertFalse(food.isEaten(0, 0), "Food should no longer be eaten after generation");
    
    // Simulate snake eating the food
    food.consume();
    assertTrue(food.isEaten(0, 0), "Food should be eaten after calling consume()");
  }

  /**
   * Tests the basic functionality of the Map class.
   * This verifies one small core rule: collision detection.
   */
  @Test
  public void testMapFunctionality() {
    int boardWidth = 600;
    int boardHeight = 600;
    int unitSize = 25;
    
    Map map = new Map(boardWidth, boardHeight, unitSize);
    Snake snake = new Snake();
    
    // Normal snake position should not collide
    assertFalse(map.checkCollision(snake), "Normal snake position should not collide");
    
    // Move snake outside boundaries
    // Move snake left to go out of bounds
    snake.setDirection('L');
    snake.move(); // This should take snake out of bounds
    assertTrue(map.checkCollision(snake), "Snake should collide with left boundary");
    
    // Reset snake
    Snake resetSnake = new Snake();
    // Move snake up to go out of bounds
    resetSnake.setDirection('U');
    resetSnake.move(); // This should take snake out of bounds
    assertTrue(map.checkCollision(resetSnake), "Snake should collide with top boundary");
  }
}