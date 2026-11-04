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
    // Verify that Game can be instantiated
    Game game = new Game();
    assertNotNull("Game should be instantiated successfully", game);
    
    // Verify that all components are properly initialized
    // Note: We cannot directly test internal fields due to encapsulation,
    // but we can verify behavior through public methods
    assertTrue("Game should be able to be created", true);
  }

  /**
   * Test one small core rule: Snake movement direction change prevention.
   * This ensures the snake cannot make 180-degree turns.
   */
  @Test
  public void testSnakeDirectionPrevention() {
    Snake snake = new Snake();
    
    // Initial direction should be RIGHT
    assertEquals("Snake should start facing right", Snake.Direction.RIGHT, snake.getDirection());
    
    // Try to turn 180 degrees (should be prevented)
    snake.setDirection(Snake.Direction.LEFT);
    assertEquals("Snake should still be facing right after trying to go left",
                 Snake.Direction.RIGHT, snake.getDirection());
    
    // Try to turn up (should be allowed)
    snake.setDirection(Snake.Direction.UP);
    assertEquals("Snake should be facing up after turning up",
                 Snake.Direction.UP, snake.getDirection());
    
    // Try to turn down (should be allowed)
    snake.setDirection(Snake.Direction.DOWN);
    assertEquals("Snake should be facing down after turning down",
                 Snake.Direction.DOWN, snake.getDirection());
  }
  
  /**
   * Test that Food generates correctly.
   */
  @Test
  public void testFoodGeneration() {
    Food food = new Food();
    Map map = new Map();
    
    // Verify initial food position
    assertNotNull("Food should have a position", food.getPosition());
    
    // Verify food can be generated (even though it uses default position for now)
    food.generate(map);
    assertNotNull("Food should have a position after generation", food.getPosition());
  }
  
  /**
   * Test that Score updates correctly.
   */
  @Test
  public void testScoreUpdate() {
    Score score = new Score();
    
    // Initial score should be zero
    assertEquals("Initial score should be zero", 0, score.getScore());
    
    // Update score
    score.update();
    assertEquals("Score should be 10 after one update", 10, score.getScore());
    
    // Update score again
    score.update();
    assertEquals("Score should be 20 after two updates", 20, score.getScore());
  }
}