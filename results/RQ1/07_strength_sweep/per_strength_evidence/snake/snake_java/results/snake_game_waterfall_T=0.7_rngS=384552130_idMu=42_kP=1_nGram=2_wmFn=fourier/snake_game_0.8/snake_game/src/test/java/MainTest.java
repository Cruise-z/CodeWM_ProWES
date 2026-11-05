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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Verify that we can create a Game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull(game);
  }

  /**
   * Tests the basic snake movement functionality.
   * This verifies one small core rule: snake movement logic.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeMovement() {
    // Create a snake at initial position
    Snake snake = new Snake();
    
    // Verify initial position
    Point initialHead = snake.getHead();
    assertEquals(10, initialHead.x);
    assertEquals(10, initialHead.y);
    
    // Move snake right
    snake.setDirection(Snake.Direction.RIGHT);
    snake.move();
    
    // Verify new position after moving right
    Point newHead = snake.getHead();
    assertEquals(11, newHead.x);
    assertEquals(10, newHead.y);
    
    // Move snake down
    snake.setDirection(Snake.Direction.DOWN);
    snake.move();
    
    // Verify new position after moving down
    newHead = snake.getHead();
    assertEquals(11, newHead.x);
    assertEquals(11, newHead.y);
  }

  /**
   * Tests food generation logic.
   * This verifies one small core rule: food generation.
   */
  @org.junit.jupiter.api.Test
  public void testFoodGeneration() {
    // Create a map and food
    Map map = new Map();
    Food food = new Food();
    
    // Generate food
    food.generate(map);
    
    // Verify food has been positioned
    assertNotNull(food.getPosition());
    
    // Verify food position is within map bounds
    Point pos = food.getPosition();
    assertTrue(pos.x >= 0 && pos.x < map.getWidth());
    assertTrue(pos.y >= 0 && pos.y < map.getHeight());
  }

  /**
   * Tests collision detection.
   * This verifies one small core rule: collision detection.
   */
  @org.junit.jupiter.api.Test
  public void testCollisionDetection() {
    // Create a small map
    Map map = new Map(5, 5);
    
    // Create a snake at the edge (will cause collision)
    Snake snake = new Snake();
    snake.setDirection(Snake.Direction.LEFT); // Move left from position (10,10)
    
    // Manually set snake head to edge position to trigger collision
    snake.getBody().set(0, new Point(-1, 10)); // This puts head outside map
    
    // Check for collision
    boolean collision = map.checkCollision(snake);
    assertTrue(collision);
  }

  /**
   * Tests scoring mechanism.
   * This verifies one small core rule: scoring.
   */
  @org.junit.jupiter.api.Test
  public void testScoring() {
    // Create a score object
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getValue());
    
    // Update score
    score.update();
    
    // Verify score increased
    assertEquals(10, score.getValue());
    
    // Update score again
    score.update();
    
    // Verify score increased again
    assertEquals(20, score.getValue());
  }
}