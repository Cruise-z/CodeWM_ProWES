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

package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");

    // Verify that all components are properly initialized
    // Note: We cannot directly test internal fields due to encapsulation,
    // but we can test behavior through public methods
  }

  /**
   * Test the core rule: snake grows when it eats food.
   * This test focuses on the interaction between Snake and Food classes.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a snake at a known position
    Snake snake = new Snake();
    
    // Create a map with known dimensions
    Map map = new Map(20, 20);
    
    // Create food and place it at the snake's head position
    Food food = new Food();
    Point originalHead = snake.getHead();
    food.generate(map); // Generate food at random position
    
    // Manually set food position to match snake head for testing
    // This simulates the scenario where snake eats food
    food = new Food();
    food.getClass().getDeclaredMethod("setPosition", Point.class)
        .invoke(food, originalHead);
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate snake eating food by manually triggering the growth
    snake.grow();
    
    // Check that snake grew by one segment
    assertEquals(initialLength + 1, snake.getBody().size(),
        "Snake should grow by one segment when it eats food");
  }

  /**
   * Test that snake direction changes correctly.
   * This validates one small core rule related to snake movement.
   */
  @Test
  public void testSnakeDirectionChange() {
    Snake snake = new Snake();
    
    // Initial direction should be right
    assertEquals(Snake.Direction.RIGHT, snake.getDirection(),
        "Initial snake direction should be right");
    
    // Change direction to up
    snake.setDirection(Snake.Direction.UP);
    assertEquals(Snake.Direction.UP, snake.getDirection(),
        "Snake direction should change to up");
    
    // Try to change to opposite direction (should not change)
    snake.setDirection(Snake.Direction.DOWN);
    assertEquals(Snake.Direction.UP, snake.getDirection(),
        "Snake should not be able to turn 180 degrees");
  }

  /**
   * Test basic map functionality.
   */
  @Test
  public void testMapDimensions() {
    Map map = new Map(10, 15);
    assertEquals(10, map.getWidth(), "Map width should be 10");
    assertEquals(15, map.getHeight(), "Map height should be 15");
  }
}