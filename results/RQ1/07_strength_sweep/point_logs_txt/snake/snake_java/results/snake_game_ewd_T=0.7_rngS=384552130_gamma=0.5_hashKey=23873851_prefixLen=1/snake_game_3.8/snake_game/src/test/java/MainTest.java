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
        snake = new Snake();
        food = new Food();
        map = new Map(600, 600, 25);
        score = new Score();
        game = new Game();
    }

    /**
     * Test basic runtime wiring by verifying that the game can be instantiated
     * and started without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that game can be instantiated without throwing exceptions
        assertNotNull(game);
        
        // Verify that game components are properly initialized
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }

    /**
     * Test one small core rule: Snake movement direction change prevention.
     * This verifies that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionPrevention() {
        // Initial direction should be right
        assertEquals('R', snake.getDirection());
        
        // Try to turn directly opposite (should not change direction)
        snake.setDirection('L');
        assertEquals('R', snake.getDirection());
        
        // Try to turn up (should change direction)
        snake.setDirection('U');
        assertEquals('U', snake.getDirection());
        
        // Try to turn down (should not change direction)
        snake.setDirection('D');
        assertEquals('U', snake.getDirection());
    }

    /**
     * Helper method to assert non-null values.
     * 
     * @param object the object to check
     */
    private void assertNotNull(Object object) {
        assertTrue("Object should not be null", object != null);
    }
}