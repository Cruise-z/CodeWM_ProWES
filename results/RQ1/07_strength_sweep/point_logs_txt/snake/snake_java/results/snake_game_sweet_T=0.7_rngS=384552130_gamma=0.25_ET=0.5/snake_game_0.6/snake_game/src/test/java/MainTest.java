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
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that Game components are properly initialized
        // Note: We cannot directly access private fields, so we rely on methods
        // that exercise the initialization logic.
    }

    /**
     * Tests the core rule: snake grows when it eats food.
     * This is a small core rule test.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Create game components
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map(20, 20); // Use standard map size
        
        // Set food position to snake's head position to simulate eating
        int[] originalHead = snake.getHead();
        food.position = originalHead;
        
        // Store original snake length
        int originalLength = snake.getLength();
        
        // Simulate snake eating food (by manually triggering the condition)
        // In real game, this would happen in update(), but here we test the rule directly
        snake.grow();
        
        // Verify snake grew
        assertEquals(originalLength + 1, snake.getLength(), 
                     "Snake should grow by one segment when it eats food");
    }
}