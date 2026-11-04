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
     * Tests that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntry() {
        // Just ensure the main method doesn't throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests that the core game logic works correctly.
     * Specifically tests that snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake
        Snake snake = new Snake();
        
        // Store initial length
        int initialLength = snake.getBody().size();
        
        // Simulate eating food (this would normally happen in the game loop)
        // For testing purposes, we directly call grow()
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}