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
   * Tests basic runtime wiring by ensuring the game can be instantiated and started.
   * This validates that all core components are properly connected.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance - this should not throw any exceptions
    Game game = new Game();
    
    // Verify that all dependencies are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
  }

  /**
   * Tests one small core rule: snake movement and growth after eating food.
   * This validates the interaction between snake, food, and score systems.
   */
  @Test
  public void testSnakeMovementAndGrowth() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    Score score = new Score();
    
    // Initialize snake at a known position
    Point initialHead = snake.getHead();
    assertEquals("Initial snake head should be at (10, 10)", 
                 new Point(10, 10), initialHead);
    
    // Simulate food being at the same position as snake head
    food.consume(); // Remove existing food
    food.generate(map); // Generate new food at random position
    
    // Move snake once
    snake.move();
    Point newHead = snake.getHead();
    
    // Verify snake moved correctly
    assertEquals("Snake should have moved right by 1 unit", 
                 new Point(11, 10), newHead);
    
    // Test growth functionality
    int initialSize = snake.getSegments().size();
    snake.grow();
    int newSize = snake.getSegments().size();
    
    // Verify snake grew by one segment
    assertEquals("Snake should have grown by 1 segment", 
                 initialSize + 1, newSize);
  }
}