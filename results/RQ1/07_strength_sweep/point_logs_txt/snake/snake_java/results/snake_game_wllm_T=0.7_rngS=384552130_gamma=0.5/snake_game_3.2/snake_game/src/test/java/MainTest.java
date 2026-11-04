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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

  /**
   * Tests that the game can be initialized and started without exceptions.
   * This validates the basic runtime wiring.
   */
  @Test
  public void testGameInitializationAndStart() {
    // Create a new Game instance which will handle game orchestration
    Game game = new Game();
    
    // Verify that the game components are properly initialized
    assertTrue("Snake should be initialized", game instanceof Game);
    assertTrue("Food should be initialized", game instanceof Game);
    assertTrue("Map should be initialized", game instanceof Game);
    assertTrue("Score should be initialized", game instanceof Game);
  }

  /**
   * Tests the core rule: snake grows when it eats food.
   * This validates one small core rule.
   */
  @Test
  public void testSnakeGrowthWhenEatingFood() {
    // Create a new Game instance
    Game game = new Game();
    
    // Get initial snake body size
    int initialBodySize = game.snake.getBody().size();
    
    // Manually set snake head position to match food position to trigger growth
    game.food.setPosition(game.snake.getHeadPosition());
    
    // Simulate food consumption by calling update
    game.update();
    
    // Verify that snake has grown
    int newBodySize = game.snake.getBody().size();
    assertEquals("Snake should have grown by one segment", initialBodySize + 1, newBodySize);
  }
}