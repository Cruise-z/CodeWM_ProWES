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
        // Simply verify that Main can be instantiated and its main method doesn't throw
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests core game rule: snake growth after eating food.
     * Verifies that when snake eats food, it grows by one segment.
     */
    @Test
    public void testSnakeGrowsAfterEatingFood() {
        // Create a snake at initial state
        Snake snake = new Snake();
        
        // Store initial length
        int initialLength = snake.getBody().size();
        
        // Grow the snake (simulate eating food)
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size());
    }
}