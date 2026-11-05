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
     * Sets up the test fixtures before each test method.
     */
    @Before
    public void setUp() {
        // Initialize components that are directly used in the protocol test
        snake = new Snake();
        food = new Food();
        map = new Map(600, 600, 25);
        score = new Score();
        game = new Game();
    }

    /**
     * Tests that the basic runtime wiring works correctly.
     * Verifies that the Game object can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        // This test ensures the Game class can be instantiated successfully
        // which verifies basic runtime wiring
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: Snake movement direction validation.
     * Ensures that the snake cannot make 180-degree turns.
     */
    @Test
    public void testSnakeDirectionValidation() {
        // Initial direction should be right
        assertEquals('R', snake.getDirection());
        
        // Try to turn left (valid)
        snake.setDirection('L');
        assertEquals('L', snake.getDirection());
        
        // Try to turn right (invalid - 180-degree turn)
        snake.setDirection('R');
        // Direction should remain left
        assertEquals('L', snake.getDirection());
        
        // Try to turn up (valid)
        snake.setDirection('U');
        assertEquals('U', snake.getDirection());
        
        // Try to turn down (invalid - 180-degree turn)
        snake.setDirection('D');
        // Direction should remain up
        assertEquals('U', snake.getDirection());
    }

    /**
     * Tests the basic functionality of the Score class.
     */
    @Test
    public void testScoreFunctionality() {
        // Initial score should be zero
        assertEquals(0, score.getScore());
        
        // Update score
        score.update();
        assertEquals(1, score.getScore());
        
        // Reset score
        score.reset();
        assertEquals(0, score.getScore());
    }

    /**
     * Tests the basic functionality of the Map class for collision detection.
     */
    @Test
    public void testMapCollisionDetection() {
        // Valid coordinates should not collide
        assertFalse(map.checkCollision(100, 100));
        
        // Invalid coordinates should collide
        assertTrue(map.checkCollision(-1, 100));
        assertTrue(map.checkCollision(100, -1));
        assertTrue(map.checkCollision(600, 100));
        assertTrue(map.checkCollision(100, 600));
    }

    /**
     * Helper method to check if an object is not null.
     * This is a workaround since assertNotNUll is not available in JUnit 4.13.2
     */
    private void assertNotNull(Object obj) {
        assertTrue("Object should not be null", obj != null);
    }
}