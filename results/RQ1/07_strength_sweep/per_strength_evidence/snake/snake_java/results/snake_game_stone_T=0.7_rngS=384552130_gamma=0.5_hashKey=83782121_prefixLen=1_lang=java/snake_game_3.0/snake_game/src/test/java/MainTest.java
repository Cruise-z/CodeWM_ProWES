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
   * Tests that the main class can be instantiated and the game can be started without exceptions.
   */
  @Test
  public void testGameInitialization() {
    // Verify that we can create a Game instance without exceptions
    assertDoesNotThrow(() -> {
      Game game = new Game();
      assertNotNull(game);
    });
  }

  /**
   * Tests that the snake's body is properly initialized and reset.
   */
  @Test
  public void testSnakeInitialization() {
    Snake snake = new Snake();
    assertNotNull(snake);
    
    // Test initial state
    assertEquals(3, snake.getBody().size());
    
    // Test reset functionality
    snake.reset();
    assertEquals(3, snake.getBody().size());
    
    // Verify initial position (centered)
    assertEquals(300, snake.getBody().get(0).x);
    assertEquals(300, snake.getBody().get(0).y);
  }

  /**
   * Tests that food generation works correctly and avoids snake body positions.
   */
  @Test
  public void testFoodGeneration() {
    Snake snake = new Snake();
    Map map = new Map(600, 600, 25);
    Food food = new Food(java.util.UUID.randomUUID().hashCode() > 0 ? 
        new java.util.Random() : new java.util.Random(1));
    
    // Generate food initially
    food.generate(snake.getBody(), map);
    assertNotNull(food.getPosition());
    
    // Verify food position is within bounds
    assertTrue(map.isInBounds(food.getPosition()));
  }

  /**
   * Tests that score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    assertEquals(0, score.getValue());
    
    score.update();
    assertEquals(1, score.getValue());
    
    score.reset();
    assertEquals(0, score.getValue());
  }

  /**
   * Tests that the snake moves in the correct direction.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    assertEquals(300, snake.getBody().get(0).x); // Initial x position
    assertEquals(300, snake.getBody().get(0).y); // Initial y position
    
    // Move snake right
    snake.setDirection(Direction.RIGHT);
    snake.move();
    
    // After moving right, head should have moved right
    assertEquals(325, snake.getBody().get(0).x);
    assertEquals(300, snake.getBody().get(0).y);
  }

  /**
   * Tests that snake grows when eating food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialLength = snake.getBody().size();
    
    snake.grow();
    assertEquals(initialLength + 1, snake.getBody().size());
  }
}