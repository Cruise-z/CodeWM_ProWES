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
     * Tests that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Test that we can call start method without exceptions
        assertDoesNotThrow(() -> game.start(), "Game start should not throw exceptions");
    }

    /**
     * Tests the core rule of snake growth when eating food.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Create a snake
        Snake snake = new Snake();
        
        // Get initial body size
        int initialSize = snake.getBody().size();
        
        // Grow the snake
        snake.grow();
        
        // Verify the snake grew by one segment
        assertEquals(initialSize + 1, snake.getBody().size(), 
            "Snake should grow by one segment when grow() is called");
    }
}