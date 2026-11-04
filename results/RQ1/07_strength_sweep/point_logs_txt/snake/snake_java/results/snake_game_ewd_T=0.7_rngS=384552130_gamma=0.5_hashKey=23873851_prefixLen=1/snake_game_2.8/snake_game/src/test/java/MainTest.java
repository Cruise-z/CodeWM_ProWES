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
 * Protocol-level test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without throwing exceptions.
   * This validates basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    Snake snake = game.getSnake();
    Food food = game.getFood();
    Map map = game.getMap();
    Score score = game.getScore();
    
    // Basic assertions to ensure components exist
    assertTrue("Snake should not be null", snake != null);
    assertTrue("Food should not be null", food != null);
    assertTrue("Map should not be null", map != null);
    assertTrue("Score should not be null", score != null);
  }

  /**
   * Tests the core rule of snake growth when eating food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a game instance
    Game game = new Game();
    
    // Get initial snake segments
    int initialLength = game.getSnake().getSegments().size();
    
    // Simulate the snake eating food by directly manipulating the game state
    // This bypasses the normal game loop for testing purposes
    game.getFood().setPosition(game.getSnake().getHead());
    
    // Perform an update cycle which should trigger food consumption
    game.update();
    
    // Verify that snake grew
    int newLength = game.getSnake().getSegments().size();
    assertEquals("Snake should have grown by one segment", initialLength + 1, newLength);
  }
  
  /**
   * Tests that the game correctly detects collisions.
   */
  @Test
  public void testCollisionDetection() {
    // Create a game instance
    Game game = new Game();
    
    // Move snake to a position that causes boundary collision
    Snake snake = game.getSnake();
    snake.setDirection(Snake.Direction.LEFT); // Move left from position (10,10) to (9,10)
    
    // Manually adjust snake head to hit boundary
    java.awt.Point boundaryPoint = new java.awt.Point(-1, 10);
    java.util.List<java.awt.Point> segments = new java.util.ArrayList<>();
    segments.add(boundaryPoint);
    segments.add(new java.awt.Point(0, 10));
    snake.setSegments(segments);
    
    // Check collision detection
    boolean collisionDetected = game.getMap().checkCollision(snake);
    
    assertTrue("Should detect boundary collision", collisionDetected);
  }
}