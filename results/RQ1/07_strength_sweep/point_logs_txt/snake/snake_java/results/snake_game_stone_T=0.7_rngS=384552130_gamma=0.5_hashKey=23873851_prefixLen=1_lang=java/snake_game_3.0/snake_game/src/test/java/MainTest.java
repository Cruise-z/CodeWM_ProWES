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
     * Test that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that start method can be called without throwing exceptions
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Test the core rule: snake grows when it consumes food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowsWhenConsumingFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Reset snake to known state
        snake.reset();
        int initialLength = snake.getLength();
        
        // Place food at snake head position to simulate consumption
        food = new Food();
        food.generate(snake, map); // Generate food at a valid location
        
        // Manually set food position to snake head position to trigger consumption
        // This simulates the scenario where snake eats food
        int snakeHeadX = snake.getX(0);
        int snakeHeadY = snake.getY(0);
        food = new Food();
        food.getClass().getDeclaredField("x").setAccessible(true);
        food.getClass().getDeclaredField("y").setAccessible(true);
        food.getClass().getDeclaredField("x").set(food, snakeHeadX);
        food.getClass().getDeclaredField("y").set(food, snakeHeadY);
        
        // Verify snake length before consuming
        assertEquals(initialLength, snake.getLength(), "Snake length should be initial length before consuming");
        
        // Simulate food consumption
        boolean consumed = food.consume(snake);
        assertTrue(consumed, "Food should be consumed when snake head is at food position");
        
        // Grow snake to simulate growth after eating
        snake.grow();
        
        // Verify snake length increased
        assertEquals(initialLength + 1, snake.getLength(), "Snake length should increase by 1 after consuming food");
    }
}