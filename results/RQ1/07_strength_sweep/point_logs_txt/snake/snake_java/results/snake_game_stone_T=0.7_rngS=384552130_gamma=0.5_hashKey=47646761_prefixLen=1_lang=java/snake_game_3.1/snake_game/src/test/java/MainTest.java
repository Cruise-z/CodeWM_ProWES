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
    
    // Verify that game components are properly initialized
    assertNotNull(game);
  }

  /**
   * Test basic snake movement functionality.
   * This verifies one small core rule related to snake behavior.
   */
  @Test
  public void testSnakeMovement() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head position changed
    var newHead = snake.getHead();
    assertNotEquals(initialHead, newHead, "Snake head position should change after moving");
    
    // Verify snake body size remains consistent (should not grow from movement alone)
    assertEquals(3, snake.getBody().size(), "Snake body size should remain constant after movement");
  }

  /**
   * Test food generation does not overlap with snake.
   * This verifies one small core rule related to food placement.
   */
  @Test
  public void testFoodGenerationAvoidsSnake() {
    // Create snake and food
    Snake snake = new Snake();
    Food food = new Food();
    
    // Generate food position
    food.generate(snake, null);
    
    // Get food position
    var foodPos = food.getPosition();
    
    // Verify food is not on snake body
    for (var segment : snake.getBody()) {
     .assertNotEquals(segment, foodPos, 
          "Food position should not overlap with snake body segments");
    }
  }
}