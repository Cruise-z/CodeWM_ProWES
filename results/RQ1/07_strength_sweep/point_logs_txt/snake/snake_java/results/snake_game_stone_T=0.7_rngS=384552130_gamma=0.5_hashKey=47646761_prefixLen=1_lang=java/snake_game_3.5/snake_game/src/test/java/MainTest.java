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
  public void testGameInitialization() {
    // Verify that we can create a game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
  }

  /**
   * Test basic snake movement functionality.
   * This verifies one small core rule: snake movement logic.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head has moved in the default right direction
    var newHead = snake.getHead();
    
    // In default configuration, snake starts moving right
    assertEquals(initialHead.x + 25, newHead.x);
    assertEquals(initialHead.y, newHead.y);
  }

  /**
   * Test food generation does not overlap with snake.
   * This verifies one small core rule: food placement logic.
   */
  @Test
  public void testFoodGeneration() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Generate food
    food.generate(snake, map);
    
    // Verify food is not on snake
    assertFalse(snake.getBody().contains(food.getPosition()));
  }
}