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
    
    // Check initial body length
    assertEquals(3, snake.getBody().size());
    
    // Check initial direction
    assertEquals(Direction.RIGHT, snake.getDirection());
  }

  /**
   * Tests that the snake grows correctly when eating food.
   */
  @Test
  public void testSnakeGrowth() {
    Snake snake = new Snake();
    int initialLength = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Check that the snake has grown by one segment
    assertEquals(initialLength + 1, snake.getBody().size());
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    assertEquals(0, score.getPoints());
    
    // Update score
    score.update();
    assertEquals(1, score.getPoints());
    
    // Reset score
    score.reset();
    assertEquals(0, score.getPoints());
  }

  /**
   * Tests that food generation produces valid positions.
   */
  @Test
  public void testFoodGeneration() {
    // Create a simple map for testing
    Map map = new Map(600, 600, 25);
    Random random = new Random();
    Food food = new Food(random);
    
    // Generate food for a snake at the origin
    Snake snake = new Snake();
    snake.reset(); // Reset to initial position
    
    // Generate food
    food.generate(snake.getBody(), map);
    assertNotNull(food.getPosition());
    
    // Verify food position is within bounds
    assertTrue(map.isValidPosition(food.getPosition()));
  }

  /**
   * Tests that collision detection works for wall boundaries.
   */
  @Test
  public void testWallCollisionDetection() {
    // Create a map
    Map map = new Map(600, 600, 25);
    
    // Create a snake near the boundary
    Snake snake = new Snake();
    snake.reset();
    
    // Move snake outside the boundary
    snake.setDirection(Direction.UP);
    snake.move();
    snake.move();
    snake.move();
    
    // Check if the head position is outside the map
    Point head = snake.getBody().get(0);
    assertFalse(map.isValidPosition(head));
  }
}