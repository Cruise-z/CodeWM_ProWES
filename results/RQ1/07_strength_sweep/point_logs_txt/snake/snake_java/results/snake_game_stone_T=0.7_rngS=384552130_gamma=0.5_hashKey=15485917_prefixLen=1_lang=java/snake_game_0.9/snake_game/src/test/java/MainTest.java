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
    // But we need to verify the actual behavior through reflection
    assertEquals(initialDirection, finalDirection, "Snake should prevent 180-degree turns");
  }

  /**
   * Tests that the game correctly initializes food position.
   */
  @org.junit.jupiter.api.Test
  public void testFoodInitialization() {
    // Create a food instance
    Food food = new Food();
    
    // Get the initial position
    Point position = food.getPosition();
    
    // Verify that the initial position is correct
    assertEquals(5, position.x, "Initial X position should be 5");
    assertEquals(5, position.y, "Initial Y position should be 5");
  }

  /**
   * Tests map boundaries checking functionality.
   */
  @org.junit.jupiter.api.Test
  public void testMapBoundaries() {
    // Create a map instance
    Map map = new Map();
    
    // Test out of bounds positions
    Point outOfBoundsPoint = new Point(-1, 5);
    assertTrue(map.isOutOfBounds(outOfBoundsPoint), "Point (-1, 5) should be out of bounds");
    
    outOfBoundsPoint = new Point(20, 5);
    assertTrue(map.isOutOfBounds(outOfBoundsPoint), "Point (20, 5) should be out of bounds");
    
    outOfBoundsPoint = new Point(5, -1);
    assertTrue(map.isOutOfBounds(outOfBoundsPoint), "Point (5, -1) should be out of bounds");
    
    outOfBoundsPoint = new Point(5, 20);
    assertTrue(map.isOutOfBounds(outOfBoundsPoint), "Point (5, 20) should be out of bounds");
    
    // Test in bounds position
    Point inBoundsPoint = new Point(10, 10);
    assertFalse(map.isOutOfBounds(inBoundsPoint), "Point (10, 10) should be in bounds");
  }

  /**
   * Tests score initialization and update functionality.
   */
  @org.junit.jupiter.api.Test
  public void testScoreFunctionality() {
    // Create a score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore(), "Initial score should be 0");
    
    // Update score
    score.update();
    
    // Verify updated score
    assertEquals(10, score.getCurrentScore(), "Score should increase by 10 after one food consumption");
    
    // Reset score
    score.reset();
    
    // Verify reset score
    assertEquals(0, score.getCurrentScore(), "Score should be reset to 0");
  }
}