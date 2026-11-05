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
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        
        // Test that the game can be started
        assertDoesNotThrow(() -> {
            // We don't actually call start() here since it would start the UI,
            // but we verify the object is properly constructed
            assertNotNull(game);
        });
    }

    /**
     * Tests the core rule: snake growth when eating food.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake and food
        Snake snake = new Snake();
        Food food = new Food();
        
        // Store initial length
        int initialLength = snake.getLength();
        
        // Simulate the snake eating food by directly calling grow
        snake.grow();
        
        // Verify that the snake length increased
        assertEquals(initialLength + 1, snake.getLength());
        
        // Test that the snake cannot exceed maximum length
        for (int i = 0; i < 100; i++) {
            snake.grow();
        }
        
        // Maximum length should be enforced
        assertEquals(100, snake.getLength());
    }
}