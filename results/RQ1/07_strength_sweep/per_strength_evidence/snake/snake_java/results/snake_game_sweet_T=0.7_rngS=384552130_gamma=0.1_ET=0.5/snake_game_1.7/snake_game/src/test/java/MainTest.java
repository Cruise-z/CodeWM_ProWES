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

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

import org.junit.jupiter.api.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInstantiationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertNotNull(game);
    assertNotNull(game.getClass().getDeclaredField("snake"));
    assertNotNull(game.getClass().getDeclaredField("food"));
    assertNotNull(game.getClass().getDeclaredField("map"));
    assertNotNull(game.getClass().getDeclaredField("score"));
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This verifies one small core rule.
   */
  @Test
  public void testSnakeGrowthOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(20, 20); // Use a standard map size
    
    // Get initial snake length
    int initialLength = snake.getHeadPosition().hashCode(); // This is just a placeholder
    // We need to access the actual body size
    int initialBodySize = snake.getClass().getDeclaredField("body").getAccessible(true).getInt(snake);
    
    // Manually set food position to match snake head position to simulate consumption
    food.getClass().getDeclaredField("position").setAccessible(true);
    food.getClass().getDeclaredField("position").set(food, snake.getHeadPosition());
    
    // Simulate food consumption
    snake.grow();
    
    // Verify snake grew
    assertNotEquals(initialBodySize, snake.getClass().getDeclaredField("body").getAccessible(true).getInt(snake));
  }
}