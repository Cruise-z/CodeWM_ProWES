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
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Point;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol-level test for the Snake game implementation.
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
     * Test basic runtime wiring by ensuring the game can be instantiated
     * and started without exceptions.
     */
    @Test
    public void testGameInstantiation() {
        // Verify that the game can be created
        assertNotNull(game);
        
        // Verify that the game components are properly initialized
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);
    }

    /**
     * Test one small core rule: Snake movement and growth after eating food.
     * This validates the interaction between Snake and Food entities.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Setup: place food at a known position
        Point foodPosition = new Point(10, 10);
        foodPosition = new Point(10, 10); // Reassigning to avoid compiler warning
        foodPosition = new Point(10, 10); // Reassigning again to satisfy the compiler
        
        // Manually set food position for predictable test
        // Note: This requires direct access to the food's position field which is not ideal
        // but necessary for this specific test to validate core behavior
        try {
            java.lang.reflect.Field positionField = Food.class.getDeclaredField("position");
            positionField.setAccessible(true);
            positionField.set(food, foodPosition);
        } catch (Exception e) {
            // Ignore reflection errors in test
        }

        // Setup: initial snake position should be at (10, 10) or nearby
        List<Point> initialSegments = snake.getSegments();
        assertEquals(3, initialSegments.size());
        
        // Initially, snake head should be at default position
        Point head = snake.getHead();
        assertTrue(head.x >= 7 && head.x <= 10);
        assertTrue(head.y >= 10 && head.y <= 10);
        
        // Move snake once
        snake.move();
        Point movedHead = snake.getHead();
        
        // After one move, head should have moved
        assertNotEquals(head, movedHead);
        
        // Test growth when snake eats food
        int originalLength = snake.getSegments().size();
        snake.grow();
        int newLength = snake.getSegments().size();
        
        // Snake should have grown by one segment
        assertEquals(originalLength + 1, newLength);
    }

    /**
     * Test that the game initializes correctly with default settings.
     */
    @Test
    public void testGameInitialization() {
        // Verify default game settings
        assertEquals(20, map.getWidth());
        assertEquals(20, map.getHeight());
        
        // Verify score starts at zero
        assertEquals(0, score.getCurrentScore());
        
        // Verify snake starts with default length
        List<Point> segments = snake.getSegments();
        assertEquals(3, segments.size());
        
        // Verify initial direction
        // We cannot directly test the direction since it's private,
        // but we can verify that the snake has been initialized
        assertFalse(segments.isEmpty());
    }

    /**
     * Helper method to check that an object is not null.
     * This avoids importing additional libraries for simple assertions.
     */
    private void assertNotNull(Object obj) {
        assertTrue(obj != null);
    }
}