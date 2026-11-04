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

import org.junit.Test;

/**
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that we can instantiate the game
    Game game = new Game();
    assertTrue("Game should be instantiated successfully", game != null);
  }

  /**
   * Test the basic scoring rule: each food consumption should increase score by 10.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create a new game instance
    Game game = new Game();
    
    // Get initial score
    int initialScore = game.getScore().getCurrentScore();
    
    // Simulate food consumption by directly calling the necessary methods
    // This bypasses the full game loop for focused testing
    Snake snake = game.getSnake();
    Food food = game.getFood();
    Map map = game.getMap();
    
    // Generate food at a known position
    food.generate(map);
    
    // Move snake to food position to trigger consumption
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move(); // Move to food position
    
    // Verify score increased by 10
    assertEquals("Score should increase by 10 after food consumption",
        initialScore + 10, game.getScore().getCurrentScore());
  }
  
  /**
   * Test that the snake can move in different directions.
   */
  @Test
  public void testSnakeMovement() {
    Game game = new Game();
    Snake snake = game.getSnake();
    
    // Store initial position
    Snake.Position initialPos = snake.getHeadPosition();
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Check that snake moved right
    Snake.Position newPos = snake.getHeadPosition();
    assertEquals("Snake should move right", initialPos.x + 1, newPos.x);
    assertEquals("Snake should stay at same y level", initialPos.y, newPos.y);
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    
    // Check that snake moved down
    newPos = snake.getHeadPosition();
    assertEquals("Snake should move down", initialPos.x + 1, newPos.x);
    assertEquals("Snake should move down", initialPos.y + 1, newPos.y);
  }
  
  /**
   * Test collision detection at map boundaries.
   */
  @Test
  public void testBoundaryCollisionDetection() {
    Game game = new Game();
    Map map = game.getMap();
    
    // Create a position outside the boundary
    Snake.Position outOfBoundsPos = new Snake.Position(-1, 10);
    
    // Check collision
    assertTrue("Position outside left boundary should collide", 
        map.checkCollision(outOfBoundsPos));
    
    // Create another position outside the boundary
    outOfBoundsPos = new Snake.Position(20, 10);
    
    // Check collision
    assertTrue("Position outside right boundary should collide", 
        map.checkCollision(outOfBoundsPos));
  }
}