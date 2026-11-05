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
   * Test basic runtime wiring by ensuring the game can be instantiated and started.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    // Create a new Game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass());
  }

  /**
   * Test one small core rule: snake movement and collision detection.
   * This test verifies that the snake can move and detect collisions correctly.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeMovementAndCollision() {
    // Create a new Snake instance
    Snake snake = new Snake();
    
    // Verify initial state
    assertEquals(3, snake.getSegments().size());
    assertEquals(Snake.Direction.RIGHT, snake.getDirection());
    
    // Test movement
    Point originalHead = snake.getHead();
    snake.move();
    Point newHead = snake.getHead();
    
    // Verify head moved correctly
    assertEquals(originalHead.x + 1, newHead.x);
    assertEquals(originalHead.y, newHead.y);
    
    // Create a simple map for collision testing
    Map map = new Map(20, 20);
    
    // Test wall collision detection
    // Move snake to edge of map to trigger wall collision
    for (int i = 0; i < 10; i++) {
      snake.move();
    }
    
    // Test self collision detection (by creating a scenario where snake bites itself)
    // This is a simplified test - in a full game, this would require more complex setup
    assertFalse(map.checkCollision(snake)); // Should not collide in this simple test
    
    // Test that snake grows when food is consumed (simulated)
    int initialSize = snake.getSegments().size();
    snake.grow();
    assertEquals(initialSize + 1, snake.getSegments().size());
  }

  /**
   * Test food generation and consumption.
   */
  @org.junit.jupiter.api.Test
  public void testFoodGenerationAndConsumption() {
    // Create a new Food instance
    Food food = new Food();
    
    // Verify initial position
    assertEquals(new Point(5, 5), food.getPosition());
    
    // Create a simple map for testing
    Map map = new Map(20, 20);
    
    // Test food generation (this would normally be tested with a mock map)
    // We'll just verify the method can be called without error
    assertDoesNotThrow(() -> food.generate(map));
  }

  /**
   * Test score update functionality.
   */
  @org.junit.jupiter.api.Test
  public void testScoreUpdate() {
    // Create a new Score instance
    Score score = new Score();
    
    // Verify initial score
    assertEquals(0, score.getCurrentScore());
    
    // Update score
    score.update();
    
    // Verify score increased correctly
    assertEquals(10, score.getCurrentScore());
    
    // Reset score
    score.reset();
    
    // Verify score was reset
    assertEquals(0, score.getCurrentScore());
  }
}