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
   */
  @Test
  public void testGameStartup() {
    // This test ensures that the main class can be instantiated and the game starts
    // without throwing exceptions, verifying basic runtime wiring.
    assertDoesNotThrow(() -> {
      Main.main(new String[]{});
    });
  }

  /**
   * Tests the basic functionality of the Score class.
   * Verifies that score can be increased and retrieved correctly.
   */
  @Test
  public void testScoreFunctionality() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // Increase score and verify
    score.increase();
    assertEquals(1, score.getValue());
    
    score.increase();
    assertEquals(2, score.getValue());
  }

  /**
   * Tests the basic functionality of the Snake class.
   * Verifies that snake can move and grow correctly.
   */
  @Test
  public void testSnakeFunctionality() {
    Snake snake = new Snake();
    
    // Initial size should be 3
    assertEquals(3, snake.getSize());
    
    // Store initial head position
    int initialHeadX = snake.getHeadX();
    int initialHeadY = snake.getHeadY();
    
    // Move snake
    snake.move();
    
    // Head position should have changed based on direction
    assertNotEquals(initialHeadX, snake.getHeadX());
    assertNotEquals(initialHeadY, snake.getHeadY());
    
    // Grow snake
    snake.grow();
    
    // Size should have increased by 1
    assertEquals(4, snake.getSize());
  }

  /**
   * Tests the basic functionality of the Food class.
   * Verifies that food can be generated and checked for being eaten.
   */
  @Test
  public void testFoodFunctionality() {
    Map map = new Map();
    Food food = new Food();
    
    // Food should be generated at a valid position
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
    assertTrue(food.getX() < map.getWidth());
    assertTrue(food.getY() < map.getHeight());
    
    // Create a snake at the same position as food
    Snake snake = new Snake();
    // Move snake to food position
    snake.setDirection(Direction.RIGHT);
    // Manually set snake head to food position for testing
    snake.body.set(0, new java.awt.Point(food.getX(), food.getY()));
    
    // Check if food is eaten
    assertTrue(food.isEaten(snake.getHeadX(), snake.getHeadY()));
  }
}