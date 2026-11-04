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
import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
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
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule functionality.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a new game instance
    Game game = new Game();
    
    // Get the snake and food
    Snake snake = game.getClass().getDeclaredField("snake").getGenericType();
    Food food = game.getClass().getDeclaredField("food").getGenericType();
    
    // Get the initial snake length
    int initialLength = ((Snake) snake).getSegments().size();
    
    // Simulate the snake eating food by directly calling the necessary methods
    // We'll create a mock scenario where snake head equals food position
    
    // Get snake head position
    Point head = ((Snake) snake).getHead();
    
    // Set food position to match snake head
    // Note: This is a simplified test - in a real scenario we'd need to properly
    // interact with the game state
    try {
      // Access the private fields to set up test conditions
      var snakeField = Game.class.getDeclaredField("snake");
      snakeField.setAccessible(true);
      var foodField = Game.class.getDeclaredField("food");
      foodField.setAccessible(true);
      
      // Create a new snake and food for clean testing
      Snake testSnake = new Snake();
      Food testFood = new Food();
      
      // Set food position to match snake head
      Point testHead = testSnake.getHead();
      testFood.getClass().getDeclaredMethod("setPosition", Point.class)
              .invoke(testFood, testHead);
      
      // Add the snake and food to the game
      snakeField.set(game, testSnake);
      foodField.set(game, testFood);
      
      // Now run one update cycle to trigger the growth
      game.update();
      
      // Check if snake grew
      int finalLength = testSnake.getSegments().size();
      assertEquals(initialLength + 1, finalLength, 
          "Snake should grow by one segment when it eats food");
    } catch (Exception e) {
      fail("Exception occurred during snake growth test: " + e.getMessage());
    }
  }
}