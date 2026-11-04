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
    
    // Update score again
    score.update();
    assertEquals(2, score.getPoints());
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
    
    // Generate food for a dummy snake body
    Snake snake = new Snake();
    food.generate(snake.getBody(), map);
    
    // Verify food position is within bounds
    assertTrue(map.isInBounds(food.getPosition()));
  }
}