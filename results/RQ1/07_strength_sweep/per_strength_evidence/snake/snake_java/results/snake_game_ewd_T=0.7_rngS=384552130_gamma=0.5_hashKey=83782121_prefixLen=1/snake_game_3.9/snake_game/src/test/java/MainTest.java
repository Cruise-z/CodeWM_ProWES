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
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing exceptions. It verifies the basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests that the core game components can be instantiated and interact correctly.
     * Specifically tests the snake movement and food consumption rules.
     */
    @Test
    public void testCoreGameRules() {
        // Create game components
        var random = new java.util.Random(0); // Fixed seed for reproducible tests
        var snake = new Snake();
        var food = new Food(random, 25, 600, 600);
        var map = new Map(600, 600, 25);
        var score = new Score();

        // Verify initial state
        assertEquals(0, score.getValue());
        assertNotNull(snake.getHead());
        assertTrue(food.isEaten(snake.getHead()));

        // Generate food at a specific location
        food.generate(25, 600, 600);
        assertFalse(food.isEaten(snake.getHead()));
        
        // Simulate snake eating food
        snake.move();
        snake.grow();
        score.update();
        
        // Verify score was updated
        assertEquals(1, score.getValue());
        
        // Verify snake grew
        assertEquals(4, snake.getBody().size());
        
        // Verify collision detection works
        assertFalse(map.checkCollision(snake));
    }
}