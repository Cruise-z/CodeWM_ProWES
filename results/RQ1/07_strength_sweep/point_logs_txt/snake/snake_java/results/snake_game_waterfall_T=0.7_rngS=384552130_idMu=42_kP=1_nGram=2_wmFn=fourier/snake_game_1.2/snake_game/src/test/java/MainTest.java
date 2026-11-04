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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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
    assertNotNull(game);
    assertNotNull(game.getSnake());
    assertNotNull(game.getFood());
    assertNotNull(game.getMap());
    assertNotNull(game.getScore());
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies the snake growth mechanism.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Set initial snake position
    snake.setPosition(10, 10);
    
    // Place food at the same position as snake head
    food.setPosition(10, 10);
    
    // Verify initial conditions
    assertEquals(0, snake.getBodySize());
    
    // Simulate snake eating food
    if (snake.getHead().equals(food.getPosition())) {
      snake.grow();
    }
    
    // Verify snake grew
    assertEquals(1, snake.getBodySize());
  }

  /**
   * Tests the core rule: score increases when snake eats food.
   * This verifies the scoring mechanism.
   */
  @Test
  public void testScoreIncreasesWhenFoodEaten() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Set initial snake position
    snake.setPosition(10, 10);
    
    // Place food at the same position as snake head
    food.setPosition(10, 10);
    
    // Verify initial score
    assertEquals(0, score.getPoints());
    
    // Simulate snake eating food
    if (snake.getHead().equals(food.getPosition())) {
      score.update();
    }
    
    // Verify score increased
    assertEquals(1, score.getPoints());
  }

  /**
   * Tests the core rule: collision detection works correctly.
   * This verifies the map collision detection.
   */
  @Test
  public void testCollisionDetection() {
    // Create game components
    Snake snake = new Snake();
    Map map = new Map();
    
    // Set snake head at boundary
    snake.setPosition(0, 10);
    
    // Check collision - should be true because x is out of bounds
    assertTrue(map.checkCollision(snake.getHead()));
    
    // Set snake head inside bounds
    snake.setPosition(10, 10);
    
    // Check collision - should be false because inside bounds
    assertFalse(map.checkCollision(snake.getHead()));
  }

  /**
   * Helper method to check if object is not null.
   * @param obj the object to check
   */
  private void assertNotNull(Object obj) {
    assertTrue("Object should not be null", obj != null);
  }
}