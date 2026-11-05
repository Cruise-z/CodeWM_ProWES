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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    
    // Test that we can call start without exception
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
  }

  /**
   * Tests the basic functionality of the snake movement and growth.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create a snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify head moved
    assertNotEquals(initialHead, snake.getHead(), "Snake head should have moved after calling move()");
    
    // Grow the snake
    snake.grow();
    
    // Verify snake grew
    assertEquals(4, snake.getBody().size(), "Snake should have grown by one segment");
  }

  /**
   * Tests that the food can be generated at a valid position.
   */
  @Test
  public void testFoodGeneration() {
    // Create food instance
    Food food = new Food();
    
    // Generate food
    food.generate(null, null);
    
    // Verify food position is accessible
    assertNotNull(food.getPosition(), "Food position should not be null");
  }

  /**
   * Tests that the score can be updated and reset correctly.
   */
  @Test
  public void testScoreUpdateAndReset() {
    // Create score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should be 1 after one update");
    
    // Reset score
    score.reset();
    
    // Verify score reset
    assertEquals(0, score.getValue(), "Score should be 0 after reset");
  }

  /**
   * Tests that the map can detect collisions correctly.
   */
  @Test
  public void testMapCollisionDetection() {
    // Create map instance
    Map map = new Map();
    
    // Test collision with boundary
    assertTrue(map.checkCollision(new java.awt.Point(-1, 0)), 
               "Point outside left boundary should collide");
    assertTrue(map.checkCollision(new java.awt.Point(600, 0)), 
               "Point outside right boundary should collide");
    assertTrue(map.checkCollision(new java.awt.Point(0, -1)), 
               "Point outside top boundary should collide");
    assertTrue(map.checkCollision(new java.awt.Point(0, 600)), 
               "Point outside bottom boundary should collide");
    
    // Test non-collision with valid point
    assertFalse(map.checkCollision(new java.awt.Point(100, 100)), 
                "Valid point inside boundaries should not collide");
  }
}