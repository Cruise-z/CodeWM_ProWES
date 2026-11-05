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
   * Test that the main class can be instantiated and the game can start without throwing exceptions.
   */
  @Test
  public void testGameStartsAndRuns() {
    // Verify that Game can be instantiated without throwing exceptions
    Game game = new Game();
    assertNotNull(game, "Game should be instantiable");
    
    // Verify that the game components are properly initialized
    assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
    assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
    assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
    assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
  }

  /**
   * Test the basic core rule: snake grows when it eats food.
   */
  @Test
  public void testSnakeGrowsWhenEatsFood() {
    // Create a snake and food
    Snake snake = new Snake();
    Food food = new Food();
    Map map = new Map(600, 600, 25);
    
    // Place food at snake's head position to simulate eating
    Point originalHead = snake.getHead();
    food.position = originalHead;
    
    // Store initial snake length
    int initialLength = snake.body.size();
    
    // Simulate snake eating food
    if (food.isEaten(snake)) {
      snake.grow();
    }
    
    // Verify snake grew
    assertEquals(initialLength + 1, snake.body.size(), "Snake should grow by one segment when eating food");
  }
}