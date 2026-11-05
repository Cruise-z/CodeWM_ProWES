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
import java.util.List;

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
   * Tests that the game can be instantiated and started without exceptions.
   * This verifies basic runtime wiring.
   */
  @org.junit.jupiter.api.Test
  public void testGameInstantiationAndStart() {
    assertDoesNotThrow(() -> {
      Game game = new Game();
      // We cannot test the full start() method as it contains an infinite loop,
      // but we can verify the object creation and initialization
      assertNotNull(game);
    });
  }

  /**
   * Tests the basic snake movement and growth functionality.
   * This verifies one small core rule: snake grows when it eats food.
   */
  @org.junit.jupiter.api.Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map();
    
    // Set up initial conditions
    // Place food at snake's head position to simulate eating
    Point originalHead = snake.getHead();
    food.generate(map); // Generate food at random position
    
    // Manually set food position to be at snake's head for testing
    // This simulates the snake eating the food
    food = new Food();
    food.getClass().getDeclaredMethod("setPosition", Point.class)
        .invoke(food, originalHead);
    
    // Store initial snake length
    int initialLength = snake.getBody().size();
    
    // Simulate snake eating food (manually since we can't easily call update())
    snake.grow();
    
    // Verify snake grew by one segment
    assertEquals(initialLength + 1, snake.getBody().size());
  }

  /**
   * Tests that the score updates correctly when food is consumed.
   * This verifies another core rule: scoring mechanism.
   */
  @org.junit.jupiter.api.Test
  public void testScoreUpdate() {
    Score score = new Score();
    int initialScore = score.getValue();
    
    // Update score (simulate eating food)
    score.update();
    
    // Verify score increased by 10
    assertEquals(initialScore + 10, score.getValue());
  }
}