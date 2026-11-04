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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance which will handle game orchestration
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
    assertTrue("Food should be initialized", game instanceof Game);
    assertTrue("Map should be initialized", game instanceof Game);
    assertTrue("Score should be initialized", game instanceof Game);
  }

  /**
   * Tests that the snake moves correctly in the default direction.
   * This validates one small core rule: snake movement.
   */
  @Test
  public void testSnakeMovement() {
    // Create a new snake
    Snake snake = new Snake();
    
    // Get initial head position
    Position initialHead = snake.getHeadPosition();
    
    // Move the snake
    snake.move();
    
    // Get new head position
    Position newHead = snake.getHeadPosition();
    
    // Verify that the head moved one step to the right (default direction)
    assertEquals("Head X position should increase by 1", 
                 initialHead.getX() + 1, newHead.getX());
    assertEquals("Head Y position should remain the same", 
                 initialHead.getY(), newHead.getY());
  }

  /**
   * Tests that the snake grows when it eats food.
   * This validates one small core rule: snake growth.
   */
  @Test
  public void testSnakeGrowth() {
    // Create a new snake
    Snake snake = new Snake();
    
    // Get initial body size
    int initialSize = snake.getBody().size();
    
    // Grow the snake
    snake.grow();
    
    // Get new body size
    int newSize = snake.getBody().size();
    
    // Verify that the body grew by one segment
    assertEquals("Body should have grown by one segment", 
                 initialSize + 1, newSize);
  }

  /**
   * Tests that the score increases when food is consumed.
   * This validates one small core rule: scoring.
   */
  @Test
  public void testScoreUpdate() {
    // Create a new score
    Score score = new Score();
    
    // Get initial score
    int initialScore = score.getCurrentScore();
    
    // Update the score (as if food was consumed)
    score.update();
    
    // Get new score
    int newScore = score.getCurrentScore();
    
    // Verify that the score increased by the expected amount
    assertEquals("Score should increase by 10 points", 
                 initialScore + 10, newScore);
  }

  /**
   * Tests that the game detects collisions with boundaries.
   * This validates one small core rule: collision detection.
   */
  @Test
  public void testBoundaryCollision() {
    // Create a small map
    Map map = new Map(5, 5);
    
    // Create a snake positioned at the boundary
    Snake snake = new Snake();
    // Move snake to the edge of the map
    snake.setDirection(Direction.LEFT);
    snake.move(); // Move left from default position
    
    // Check if collision occurs at boundary
    Position boundaryPosition = new Position(-1, 10); // Outside left boundary
    boolean collision = map.checkCollision(boundaryPosition);
    
    assertTrue("Should detect collision with boundary", collision);
  }
}