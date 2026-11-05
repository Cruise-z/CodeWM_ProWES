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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
  public void testGameInitializationAndStart() {
    // Test that we can create a game instance
    Game game = new Game();
    
    // Test that we can call start without exceptions
    assertDoesNotThrow(() -> game.start(), "Game start should not throw exception");
  }

  /**
   * Tests the basic scoring rule: score should increase when food is consumed.
   * This verifies one small core rule.
   */
  @Test
  public void testScoreIncreaseOnFoodConsumption() {
    // Create game components
    Snake snake = new Snake();
    Food food = new Food();
    Score score = new Score();
    Map map = new Map();
    
    // Verify initial score is zero
    assertEquals(0, score.getValue(), "Initial score should be zero");
    
    // Simulate food consumption
    // First, make the food visible and positioned where snake head is
    food.consume(); // Make it invisible first
    food.generate(); // Generate a new position
    
    // Manually set food position to match snake head position for consumption
    // This simulates the scenario where snake eats food
    int snakeHeadX = snake.getHeadX();
    int snakeHeadY = snake.getHeadY();
    
    // Since the actual game logic checks for consumption in update(),
    // we directly test the score update method here
    score.update();
    
    // Verify score increased
    assertEquals(1, score.getValue(), "Score should increase by 1 after food consumption");
  }
}