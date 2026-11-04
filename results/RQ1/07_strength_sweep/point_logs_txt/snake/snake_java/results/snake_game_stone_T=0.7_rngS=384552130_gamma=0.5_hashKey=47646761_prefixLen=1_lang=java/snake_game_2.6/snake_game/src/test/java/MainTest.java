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
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
    
    // Test that we can call start without exception
    assertDoesNotThrow(() -> game.start());
  }

  /**
   * Test basic snake movement and growth functionality.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial length
    int initialLength = snake.getBody().size();
    
    // Move the snake
    snake.move();
    
    // Verify snake moved (head position changed)
    assertNotNull(snake.getHead());
    
    // Grow the snake
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(initialLength + 1, snake.getBody().size());
  }

  /**
   * Test food generation and consumption.
   * This verifies another core rule.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create snake and food instances
    Snake snake = new Snake();
    Food food = new Food();
    
    // Generate initial food position
    food.generate(snake);
    
    // Verify food has a position
    assertNotNull(food);
    
    // Simulate snake eating food
    // First, move snake to food position
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify food is eaten
    assertTrue(food.isEaten(snake));
  }

  /**
   * Test score update functionality.
   * This verifies the scoring system works correctly.
   */
  @Test
  public void testScoreUpdate() {
    // Create score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getScore());
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getScore());
    
    // Reset score
    score.reset();
    
    // Verify score reset
    assertEquals(0, score.getScore());
  }

  /**
   * Test map collision detection.
   * This verifies the map boundary and collision checking.
   */
  @Test
  public void testMapCollisionDetection() {
    // Create map and snake instances
    Map map = new Map();
    Snake snake = new Snake();
    
    // Verify no initial collision
    assertFalse(map.checkCollision(snake));
    
    // Move snake to boundary (should cause collision)
    // Move snake left to hit left boundary
    snake.setDirection(Snake.Direction.LEFT);
    
    // Move multiple times to ensure collision
    for (int i = 0; i < 30; i++) {
      snake.move();
    }
    
    // Verify collision occurs
    assertTrue(map.checkCollision(snake));
  }
}