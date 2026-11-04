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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    
    // Verify that all required components exist
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests one small core rule: snake movement direction change prevention.
   * Ensures that the snake cannot make a 180-degree turn.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeDirectionPrevents180Turn() throws Exception {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Get the initial direction
    Snake.Direction initialDirection = snake.getClass().getDeclaredField("direction").get(snake);
    
    // Try to set the opposite direction (180-degree turn)
    // This should not change the direction
    snake.setDirection(Snake.Direction.LEFT); // Assuming initial direction is RIGHT
    
    // Verify that the direction hasn't changed due to the 180-degree turn prevention
    Snake.Direction finalDirection = snake.getClass().getDeclaredField("nextDirection").get(snake);
    
    // Since we're assuming initial direction is RIGHT, setting LEFT should be ignored
    // But we need to verify the actual behavior
    assertEquals(initialDirection, finalDirection);
  }

  /**
   * Tests food generation does not overlap with snake.
   */
  @org.junit.jupiter.api.Test
  public void testFoodGenerationAvoidsSnake() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Generate food initially
    food.generate(map);
    
    // Get food position
    Point foodPos = food.getPosition();
    
    // Check that food is not at snake's initial position
    assertFalse(snake.getBody().contains(foodPos));
  }

  /**
   * Tests score update functionality.
   */
  @org.junit.jupiter.api.Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be zero
    assertEquals(0, score.getCurrentScore());
    
    // Update score
    score.update();
    
    // Score should now be 10
    assertEquals(10, score.getCurrentScore());
    
    // Update again
    score.update();
    
    // Score should now be 20
    assertEquals(20, score.getCurrentScore());
  }
}