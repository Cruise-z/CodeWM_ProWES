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
     * Verifies that the main game components can be instantiated and initialized properly.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that components can be created without throwing exceptions
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
        assertNotNull(game);
        
        // Verify initial state of snake
        assertEquals(3, snake.getBodyLength());
        assertEquals('R', snake.getDirection());
        
        // Verify initial state of score
        assertEquals(0, score.getScore());
        
        // Verify initial state of map
        assertFalse(map.checkCollision(100, 100));
        assertTrue(map.checkCollision(-10, 100));
        assertTrue(map.checkCollision(100, -10));
        assertTrue(map.checkCollision(610, 100));
        assertTrue(map.checkCollision(100, 610));
    }

    /**
     * Tests one small core rule: snake growth when eating food.
     * This verifies the basic interaction between snake and food entities.
     */
    @Test
    public void testSnakeGrowthWhenEatingFood() {
        // Reset snake to initial state
        snake.reset();
        
        // Initially snake length should be 3
        assertEquals(3, snake.getBodyLength());
        
        // Simulate snake eating food by growing it manually
        snake.grow();
        
        // After growing, snake length should be 4
        assertEquals(4, snake.getBodyLength());
        
        // Verify score updates when food is consumed
        int initialScore = score.getScore();
        score.update();
        assertEquals(initialScore + 1, score.getScore());
        
        // Verify food can be generated
        food.generate(snake);
        assertTrue(food.getX() >= 0);
        assertTrue(food.getY() >= 0);
    }

    /**
     * Helper method to check if object is not null.
     * This avoids importing Optional or using newer Java features
     * that might not be available in older Java versions.
     */
    private void assertNotNull(Object obj) {
        if (obj == null) {
            throw new AssertionError("Object should not be null");
        }
    }
}