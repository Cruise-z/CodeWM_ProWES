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

import java.awt.Point;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests basic runtime wiring by creating game components and verifying they can be instantiated.
   */
  @Test
  public void testBasicRuntimeWiring() {
    // Test that all core components can be instantiated
    Game game = new Game();
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();

    // Verify that components are not null
    assertTrue("Game should be instantiated", game != null);
    assertTrue("Snake should be instantiated", snake != null);
    assertTrue("Food should be instantiated", food != null);
    assertTrue("Map should be instantiated", map != null);
    assertTrue("Score should be instantiated", score != null);
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake and food
    Snake snake = game.getSnake(); // This requires modification to Game.java to expose snake
    Food food = game.getFood();   // This requires modification to Game.java to expose food
    
    // Get initial snake length
    int initialLength = snake.getSegments().size();
    
    // Simulate food being eaten (manually for test purposes)
    // Move snake to food position
    Point head = snake.getHead();
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Manually set food position to snake head position to simulate eating
    food.setPosition(new Point(head.x + 1, head.y)); // Move food to next position
    
    // Check if snake grew
    int finalLength = snake.getSegments().size();
    
    // Verify snake grew by one segment
    assertEquals("Snake should have grown by one segment", initialLength + 1, finalLength);
  }

  /**
   * Tests basic collision detection functionality.
   */
  @Test
  public void testCollisionDetection() {
    // Create a simple map
    Map map = new Map(10, 10);
    
    // Create a snake
    Snake snake = new Snake();
    
    // Test boundary collision
    // Move snake outside map boundaries
    snake.setDirection(Snake.Direction.LEFT);
    for (int i = 0; i < 15; i++) {  // Move left beyond boundary
      snake.move();
    }
    
    // Check if collision occurred
    boolean collision = map.checkCollision(snake);
    assertTrue("Snake should collide with boundary", collision);
  }

  /**
   * Tests scoring functionality.
   */
  @Test
  public void testScoring() {
    // Create a score object
    Score score = new Score();
    
    // Get initial score
    int initialScore = score.getCurrentScore();
    
    // Update score (simulate eating food)
    score.update();
    
    // Check if score increased correctly
    assertEquals("Score should increase by 10", initialScore + 10, score.getCurrentScore());
  }
}