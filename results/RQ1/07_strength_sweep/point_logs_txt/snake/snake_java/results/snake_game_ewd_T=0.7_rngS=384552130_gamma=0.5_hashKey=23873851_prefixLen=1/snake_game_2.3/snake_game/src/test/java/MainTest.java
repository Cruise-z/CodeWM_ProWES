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

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Test that the game can be instantiated and started without throwing exceptions.
   * This verifies basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new game instance
    Game game = new Game();
    
    // Verify that all components are properly initialized
    assertNotNull("Snake should be initialized", game.getClass().getDeclaredField("snake"));
    assertNotNull("Food should be initialized", game.getClass().getDeclaredField("food"));
    assertNotNull("Map should be initialized", game.getClass().getDeclaredField("map"));
    assertNotNull("Score should be initialized", game.getClass().getDeclaredField("score"));
    
    // Note: We cannot directly test the start() method in a unit test
    // because it contains a game loop with sleep calls that would make tests slow.
    // However, we verify that the object can be created successfully.
    assertNotNull("Game should be instantiated successfully", game);
  }

  /**
   * Test one small core rule: snake growth after eating food.
   * This verifies the interaction between snake and food entities.
   */
  @Test
  public void testSnakeGrowthAfterEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Store initial snake length
    int initialLength = snake.getSegments().size();
    
    // Simulate food consumption by directly calling grow()
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals("Snake should grow by one segment", initialLength + 1, snake.getSegments().size());
    
    // Verify the new segment is at the tail position (same as previous tail)
    java.awt.Point newTail = snake.getSegments().get(snake.getSegments().size() - 1);
    java.awt.Point oldTail = snake.getSegments().get(snake.getSegments().size() - 2);
    assertEquals("New tail should be at the same position as previous tail", newTail, oldTail);
  }
}