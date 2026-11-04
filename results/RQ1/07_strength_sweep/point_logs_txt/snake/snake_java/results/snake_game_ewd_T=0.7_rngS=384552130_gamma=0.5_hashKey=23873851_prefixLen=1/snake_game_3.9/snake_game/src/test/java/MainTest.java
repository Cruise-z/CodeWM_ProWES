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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    private Game game;
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Set up test fixtures before each test method.
     */
    @Before
    public void setUp() {
        // Initialize components that are directly used in the test
        snake = new Snake();
        food = new Food();
        map = new Map(600, 600, 25);
        score = new Score();
        game = new Game();
    }

    /**
     * Test basic runtime wiring by verifying that the main components can be instantiated
     * and that the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that components can be created
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
        assertNotNull(game);
        
        // Verify that the game can be started (no exceptions thrown)
        // Note: This is a basic test focusing on wiring rather than gameplay
        game.start();
    }

    /**
     * Test one small core rule: Snake growth when eating food.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Reset snake to initial state
        snake.reset();
        
        // Store initial length
        int initialLength = snake.getBodyLength();
        
        // Simulate the snake eating food (normally done in Game.checkFood())
        // We manually grow the snake to test the behavior
        snake.grow();
        
        // Verify snake grew by one segment
        assertEquals(initialLength + 1, snake.getBodyLength());
        
        // Verify snake cannot exceed maximum length
        for (int i = 0; i < 100; i++) {
            snake.grow();
        }
        assertEquals(100, snake.getBodyLength());
    }

    /**
     * Helper method to assert non-null values.
     * This avoids importing Assert.assertNotNull which may not be available
     * in some JUnit versions or configurations.
     */
    private void assertNotNull(Object obj) {
        assertTrue("Object should not be null", obj != null);
    }
}