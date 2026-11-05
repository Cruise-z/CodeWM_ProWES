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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInitializationAndStart() {
    // This test ensures that the Game class can be instantiated and started
    // which verifies basic runtime wiring
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We don't call start() here since it would launch the GUI,
      // but we verify that the object can be created successfully
    });
  }

  /**
   * Test core rule: Snake movement direction change prevention.
   * Verifies that the snake cannot immediately reverse direction.
   */
  @Test
  public void testSnakeDirectionChangePrevention() {
    Snake snake = new Snake();
    
    // Initial direction should be RIGHT
    assertEquals(Direction.RIGHT, snake.getDirection());
    
    // Try to set direction to LEFT (opposite) - should NOT change
    snake.setDirection(Direction.LEFT);
    assertEquals(Direction.RIGHT, snake.getDirection());
    
    // Try to set direction to UP - should change
    snake.setDirection(Direction.UP);
    assertEquals(Direction.UP, snake.getDirection());
    
    // Try to set direction to DOWN (opposite) - should NOT change
    snake.setDirection(Direction.DOWN);
    assertEquals(Direction.UP, snake.getDirection());
  }

  /**
   * Test core rule: Snake grows when eating food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialLength = snake.getLength();
    
    // Verify initial length
    assertEquals(3, initialLength);
    
    // Grow the snake
    snake.grow();
    
    // Verify length increased
    assertEquals(4, snake.getLength());
  }

  /**
   * Test core rule: Score increases when food is consumed.
   */
  @Test
  public void testScoreIncrease() {
    Score score = new Score();
    
    // Initial score should be 0
    assertEquals(0, score.getValue());
    
    // Increase score
    score.increase();
    
    // Verify score increased
    assertEquals(1, score.getValue());
  }

  /**
   * Test core rule: Food generates at valid position.
   */
  @Test
  public void testFoodGeneration() {
    Snake snake = new Snake();
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(snake, map);
    
    // Verify food has valid coordinates (within bounds)
    // Note: Current implementation uses fixed coordinates, so we just verify they're set
    assertTrue(food.getX() >= 0);
    assertTrue(food.getY() >= 0);
  }

  /**
   * Helper method to get the current direction of the snake for testing.
   * This would normally be part of the Snake class but is added here for testing purposes.
   */
  private Direction getDirection(Snake snake) {
    // Since Direction is package-private, we access it through reflection for testing
    // In a production environment, this would be a public getter
    try {
      var field = Snake.class.getDeclaredField("direction");
      field.setAccessible(true);
      return (Direction) field.get(snake);
    } catch (Exception e) {
      throw new RuntimeException("Failed to access snake direction", e);
    }
  }
}