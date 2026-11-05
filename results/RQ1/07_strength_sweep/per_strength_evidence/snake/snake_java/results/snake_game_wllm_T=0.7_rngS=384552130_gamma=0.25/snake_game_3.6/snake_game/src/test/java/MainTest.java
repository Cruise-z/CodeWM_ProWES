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
    // Create a new game instance - this tests the basic runtime wiring
    Game game = new Game();
    
    // Verify that the game components were initialized
    assertNotNull(game, "Game should be instantiated successfully");
    
    // Test that the game can be started without throwing exceptions
    assertDoesNotThrow(() -> game.start(), "Game should start without throwing exceptions");
  }

  /**
   * Tests one small core rule: snake movement and growth when eating food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeMovementAndGrowth() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20);
    Score score = new Score();
    
    // Save initial state
    int initialLength = snake.getBody().size();
    int initialScore = score.getCurrentScore();
    
    // Move snake once to ensure it's in motion
    snake.move();
    
    // Simulate food consumption
    // First, we need to place food at the snake's head position
    food.consume();
    food.generate(map);
    
    // Now simulate the snake eating the food
    // We manually set the food position to match snake head for testing
    food = new Food();
    food.getPosition().x = snake.getHead().x;
    food.getPosition().y = snake.getHead().y;
    
    // Grow the snake (simulating eating food)
    snake.grow();
    
    // Check that snake grew
    assertEquals(initialLength + 1, snake.getBody().size(), 
        "Snake should have grown by one segment after eating food");
    
    // Test score update
    score.update();
    assertEquals(initialScore + 10, score.getCurrentScore(), 
        "Score should increase by 10 points when food is eaten");
  }
}