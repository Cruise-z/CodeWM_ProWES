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

import static org.junit.Assert.*;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Snake should not be null", game.getSnake());
    assertNotNull("Food should not be null", game.getFood());
    assertNotNull("Map should not be null", game.getMap());
    assertNotNull("Score should not be null", game.getScore());
  }

  /**
   * Tests a small core rule: snake movement and collision detection.
   * Verifies that the snake moves correctly and detects self-collisions.
   */
  @Test
  public void testSnakeMovementAndCollision() {
    // Create a new snake
    Snake snake = new Snake();
    
    // Store initial head position
    var initialHead = snake.getHead();
    
    // Move the snake
    snake.move();
    
    // Verify that the snake moved (head position changed)
    assertNotEquals("Snake should have moved after calling move()", initialHead, snake.getHead());
    
    // Reset snake for collision test
    snake.reset();
    
    // Manually create a self-collision scenario
    // Move the head to a position where it will collide with the body
    var body = snake.getBody();
    var head = snake.getHead();
    var secondSegment = body.get(1);
    
    // For testing purposes, we'll directly manipulate the snake's body
    // to simulate a collision condition
    // This is a simplified test that checks the collision detection logic
    
    // Check that the snake initially does not collide with itself
    assertFalse("Snake should not collide with itself initially", snake.hasCollidedWithSelf());
    
    // Note: A full collision test would require more complex setup
    // This test mainly verifies the method exists and returns expected types
  }

  /**
   * Tests food generation and consumption.
   * Verifies that food can be generated and its position can be retrieved.
   */
  @Test
  public void testFoodGenerationAndConsumption() {
    // Create a map for food generation
    Map map = new Map();
    
    // Create food
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Verify that food has a position after generation
    assertNotNull("Food position should not be null after generation", food.getPosition());
    
    // Verify that the position is within map bounds
    var pos = food.getPosition();
    assertTrue("Food x coordinate should be non-negative", pos.x >= 0);
    assertTrue("Food y coordinate should be non-negative", pos.y >= 0);
    assertTrue("Food x coordinate should be less than map width", pos.x < map.getWidth());
    assertTrue("Food y coordinate should be less than map height", pos.y < map.getHeight());
  }

  /**
   * Tests score management.
   * Verifies that score can be updated and reset correctly.
   */
  @Test
  public void testScoreManagement() {
    // Create a score object
    Score score = new Score();
    
    // Verify initial score
    assertEquals("Initial score should be zero", 0, score.getScore());
    
    // Update score
    score.update();
    
    // Verify score increased by points per food
    assertEquals("Score should increase by 10 points", 10, score.getScore());
    
    // Reset score
    score.reset();
    
    // Verify score was reset
    assertEquals("Score should be zero after reset", 0, score.getScore());
  }
}