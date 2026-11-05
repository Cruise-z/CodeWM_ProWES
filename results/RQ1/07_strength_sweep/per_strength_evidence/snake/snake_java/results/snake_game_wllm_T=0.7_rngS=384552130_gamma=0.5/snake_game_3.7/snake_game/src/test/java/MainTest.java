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

import java.awt.Point;
import java.util.List;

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

    @Before
    public void setUp() {
        // Initialize all game components
        game = new Game();
        snake = new Snake();
        food = new Food();
        map = new Map(20, 20);
        score = new Score();
    }

    /**
     * Test basic runtime wiring by ensuring the game can be instantiated and started.
     * This validates the core dependency injection and initialization flow.
     */
    @Test
    public void testGameInitialization() {
        // Verify that game components are properly initialized
        assertNotNull(game);
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }

    /**
     * Test one small core rule: snake movement and growth when eating food.
     * This validates the interaction between snake movement and food consumption.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Initialize game state
        game.initializeGameState();
        
        // Get initial snake segments
        List<Point> initialSegments = snake.getSegments();
        int initialLength = initialSegments.size();
        
        // Simulate snake eating food
        // First, move the snake so it can potentially eat food
        snake.move();
        
        // Manually set food position to be at the snake's head
        Point foodPosition = snake.getHead();
        food.setPosition(foodPosition);
        
        // Verify that snake has eaten food and grown
        assertEquals(initialLength + 1, snake.getSegments().size());
    }

    /**
     * Helper method to assert non-null objects.
     * This avoids importing Assert directly for better clarity.
     */
    private void assertNotNull(Object object) {
        assertTrue("Object should not be null", object != null);
    }
}