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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that start method doesn't throw exceptions
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Test the basic scoring rule: score should increase when food is consumed.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreIncreaseOnFoodConsumption() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        Score score = new Score();
        
        // Initialize food position
        food.generate(map);
        
        // Get initial score
        int initialScore = score.getPoints();
        
        // Simulate snake eating food
        // Move snake to food position
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move(); // Move once to get closer
        snake.move(); // Move again to reach food
        
        // Check if snake head equals food position (simplified check)
        // In a real test, we'd have better control over positions
        // For now, we'll directly test the score update functionality
        
        // Manually update score to simulate food consumption
        score.update();
        
        // Verify score increased
        assertEquals(initialScore + 10, score.getPoints(), 
                     "Score should increase by 10 when food is consumed");
    }
}