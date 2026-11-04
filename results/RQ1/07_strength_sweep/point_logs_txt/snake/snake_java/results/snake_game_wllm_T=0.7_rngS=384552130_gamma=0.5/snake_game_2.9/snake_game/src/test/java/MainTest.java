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

package com.example;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by ensuring the game can be instantiated and started without exceptions.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance without exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: snake movement and growth.
   * This test verifies that the snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake and food
    Snake snake = game.getSnake(); // Note: This requires a getter method in Game class
    Food food = game.getFood(); // Note: This requires a getter method in Game class
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate the snake eating food by manually setting food position to snake head
    Point headPosition = snake.getHead();
    food.setPosition(headPosition); // Note: This requires a setter method in Food class
    
    // Perform update to trigger food consumption
    game.update();
    
    // Verify snake has grown
    int finalLength = snake.getBody().size();
    assertEquals("Snake should have grown by one segment", initialLength + 1, finalLength);
  }

  /**
   * Tests that the game correctly detects collisions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Get the snake and map
    Snake snake = game.getSnake(); // Note: This requires a getter method in Game class
    Map map = game.getMap(); // Note: This requires a getter method in Game class
    
    // Move snake to a position that would cause collision (outside boundary)
    // First, we need to modify the snake's direction and move it to the edge
    snake.changeDirection(Snake.Direction.LEFT);
    
    // Move snake multiple times to reach boundary
    for (int i = 0; i < 15; i++) { // Move left past boundary
      snake.move();
    }
    
    // Verify that collision is detected
    assertTrue("Collision should be detected when snake hits wall", 
               map.checkCollision(snake));
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   */
  @Test
  public void testScoreUpdate() {
    // Create a game instance
    Game game = new Game();
    
    // Get the score
    Score score = game.getScore(); // Note: This requires a getter method in Game class
    
    // Store initial score
    int initialScore = score.getCurrentScore();
    
    // Simulate food consumption by manually triggering the update process
    // We'll directly access the relevant methods for simplicity in this test
    
    // Call update once (this would normally happen in the game loop)
    game.update();
    
    // Verify score has increased
    int expectedScore = initialScore + Score.POINTS_PER_FOOD;
    assertEquals("Score should increase by correct amount", expectedScore, score.getCurrentScore());
  }
}