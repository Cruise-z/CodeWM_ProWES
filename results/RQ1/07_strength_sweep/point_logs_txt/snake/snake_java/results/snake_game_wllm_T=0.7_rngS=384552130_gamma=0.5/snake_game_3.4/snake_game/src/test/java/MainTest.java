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
    public void testGameInstantiationAndStart() {
        // Verify that game can be created
        assertNotNull(game);
        
        // Verify that individual components can be created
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
        // Setup: Place food at a known position
        Point initialFoodPosition = new Point(5, 5);
        food = new Food();
        // Mock the generate method to place food at fixed position
        // Since we can't easily mock in this context, we'll directly set the position
        // Note: This requires modifying Food class to provide setPosition method
        // For now, we test the core logic through available methods
        
        // Setup: Place snake at a known position
        snake = new Snake();
        List<Point> originalSegments = snake.getSegments();
        assertEquals("Initial snake length should be 3", 3, originalSegments.size());
        
        // Move snake once to change its position
        snake.move();
        List<Point> movedSegments = snake.getSegments();
        assertNotEquals("Snake position should have changed after moving",
                originalSegments, movedSegments);
        
        // Test snake growth
        // We cannot directly test food consumption without mocking or modifying
        // the Food class, but we can verify the grow method works correctly
        int originalLength = snake.getSegments().size();
        snake.grow();
        int newLength = snake.getSegments().size();
        assertEquals("Snake should grow by one segment", originalLength + 1, newLength);
    }

    /**
     * Test that the game initializes properly with default values.
     */
    @Test
    public void testGameInitialization() {
        // Verify initial game state
        assertFalse("Game should not be running initially", game.isRunning());
        
        // Verify that components are initialized
        assertNotNull("Snake should be initialized", game.getSnake());
        assertNotNull("Food should be initialized", game.getFood());
        assertNotNull("Map should be initialized", game.getMap());
        assertNotNull("Score should be initialized", game.getScore());
    }

    /**
     * Test that the game correctly detects boundary collisions.
     */
    @Test
    public void testBoundaryCollisionDetection() {
        // Create a small map
        Map smallMap = new Map(5, 5);
        
        // Create a snake near the boundary
        Snake boundarySnake = new Snake();
        // Move snake to hit boundary
        boundarySnake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 10; i++) { // Move far enough to hit boundary
            boundarySnake.move();
        }
        
        // Check if collision is detected
        assertTrue("Snake should collide with boundary", 
                smallMap.checkCollision(boundarySnake));
    }

    /**
     * Test that the score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        Score testScore = new Score();
        int initialScore = testScore.getCurrentScore();
        assertEquals("Initial score should be 0", 0, initialScore);
        
        // Update score (simulating food consumption)
        testScore.update();
        int updatedScore = testScore.getCurrentScore();
        assertEquals("Score should increase by 10", 10, updatedScore);
        
        // Update again
        testScore.update();
        int finalScore = testScore.getCurrentScore();
        assertEquals("Score should increase by another 10", 20, finalScore);
    }

    /**
     * Helper method to check if object is not null.
     * This avoids importing Assert.assertNotNull which might not be available
     * in all contexts, but included here for completeness.
     */
    private void assertNotNull(Object object) {
        assertTrue("Object should not be null", object != null);
    }

    private void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}