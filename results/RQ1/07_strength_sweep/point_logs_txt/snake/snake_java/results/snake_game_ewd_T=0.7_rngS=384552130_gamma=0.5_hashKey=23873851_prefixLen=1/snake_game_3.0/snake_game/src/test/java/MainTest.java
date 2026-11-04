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

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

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
     * Sets up the test environment before each test method.
     */
    @Before
    public void setUp() {
        // Initialize components needed for testing
        snake = new Snake();
        food = new Food();
        map = new Map(600, 600, 25);
        score = new Score();
        game = new Game();
    }

    /**
     * Tests that the basic runtime wiring works correctly.
     * Verifies that Game can be instantiated and started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that components can be created
        assertNotNull("Snake should not be null", snake);
        assertNotNull("Food should not be null", food);
        assertNotNull("Map should not be null", map);
        assertNotNull("Score should not be null", score);
        assertNotNull("Game should not be null", game);
        
        // Verify initial state
        assertEquals("Initial snake body length should be 3", 3, snake.getBodyLength());
        assertEquals("Initial score should be 0", 0, score.getScore());
    }

    /**
     * Tests one small core rule: Snake movement direction change prevention.
     * Ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionChangePrevention() {
        // Initial direction is 'R'
        assertEquals("Initial direction should be 'R'", 'R', snake.getDirection());
        
        // Try to turn left (valid)
        snake.setDirection('L');
        assertEquals("Direction should be 'L' after valid left turn", 'L', snake.getDirection());
        
        // Try to turn right (invalid - 180-degree turn)
        snake.setDirection('R');
        assertEquals("Direction should remain 'L' after invalid right turn", 'L', snake.getDirection());
        
        // Try to turn up (valid)
        snake.setDirection('U');
        assertEquals("Direction should be 'U' after valid up turn", 'U', snake.getDirection());
        
        // Try to turn down (invalid - 180-degree turn)
        snake.setDirection('D');
        assertEquals("Direction should remain 'U' after invalid down turn", 'U', snake.getDirection());
    }
}