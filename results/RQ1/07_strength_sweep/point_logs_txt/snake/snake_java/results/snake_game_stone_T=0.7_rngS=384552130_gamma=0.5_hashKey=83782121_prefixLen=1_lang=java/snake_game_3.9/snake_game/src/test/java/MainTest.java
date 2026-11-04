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
   * Tests that the snake's initial state is correct.
   */
  @Test
  public void testSnakeInitialState() {
    Snake snake = new Snake();
    assertNotNull(snake);
    
    // Check initial direction
    assertEquals(Direction.RIGHT, snake.getDirection());
    
    // Check initial body size
    assertEquals(3, snake.getBody().size());
    
    // Check initial body positions (should be at center of board)
    assertEquals(10, snake.getBody().get(0).x);
    assertEquals(10, snake.getBody().get(0).y);
    assertEquals(9, snake.getBody().get(1).x);
    assertEquals(10, snake.getBody().get(1).y);
    assertEquals(8, snake.getBody().get(2).x);
    assertEquals(10, snake.getBody().get(2).y);
  }

  /**
   * Tests that the snake moves correctly in the initial direction.
   */
  @Test
  public void testSnakeMovement() {
    Snake snake = new Snake();
    assertNotNull(snake);
    
    // Store initial position
    Point initialHead = new Point(snake.getBody().get(0));
    
    // Move the snake
    snake.move();
    
    // Check that head has moved one unit right
    assertEquals(initialHead.x + 1, snake.getBody().get(0).x);
    assertEquals(initialHead.y, snake.getBody().get(0).y);
  }

  /**
   * Tests that the snake grows when instructed.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Check that size increased
    assertEquals(initialSize + 1, snake.getBody().size());
  }

  /**
   * Tests that food generation works correctly and avoids snake body positions.
   */
  @Test
  public void testFoodGeneration() {
    Random random = new Random(123); // Fixed seed for reproducible results
    Food food = new Food(random);
    Snake snake = new Snake();
    Map map = new Map(600, 600, 25);
    
    // Generate food initially
    food.generate(snake.getBody(), map);
    Point foodPosition = food.getPosition();
    
    // Verify food position is within bounds
    assertTrue(map.isInBounds(foodPosition));
    
    // Verify food position does not overlap with snake body
    for (Point segment : snake.getBody()) {
      assertNotEquals(segment, foodPosition);
    }
  }

  /**
   * Tests that score increases correctly.
   */
  @Test
  public void testScoreIncrease() {
    Score score = new Score();
    assertEquals(0, score.getValue());
    
    // Increase score
    score.increase();
    assertEquals(1, score.getValue());
    
    // Increase again
    score.increase();
    assertEquals(2, score.getValue());
  }

  /**
   * Tests that score resets correctly.
   */
  @Test
  public void testScoreReset() {
    Score score = new Score();
    score.increase();
    score.increase();
    assertEquals(2, score.getValue());
    
    // Reset score
    score.reset();
    assertEquals(0, score.getValue());
  }

  /**
   * Tests that the map correctly identifies positions within bounds.
   */
  @Test
  public void testMapBoundsChecking() {
    Map map = new Map(600, 600, 25);
    
    // Test valid position
    assertTrue(map.isInBounds(new Point(10, 10)));
    
    // Test invalid positions
    assertFalse(map.isInBounds(new Point(-1, 10)));
    assertFalse(map.isInBounds(new Point(10, -1)));
    assertFalse(map.isInBounds(new Point(25, 10))); // Beyond width
    assertFalse(map.isInBounds(new Point(10, 25))); // Beyond height
  }
}