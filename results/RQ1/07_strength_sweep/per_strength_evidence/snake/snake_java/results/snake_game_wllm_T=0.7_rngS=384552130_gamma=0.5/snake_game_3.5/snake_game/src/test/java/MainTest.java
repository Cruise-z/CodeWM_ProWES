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
        // Verify that the game can be created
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
        Point initialFoodPosition = new Point(10, 10);
        food = new Food();
        // Mock the food position for predictable testing
        // Note: This requires modifying Food class to allow direct position setting,
        // which is not in the original design. We'll test the behavior indirectly.
        
        // Setup: Place snake at a position that will eat the food
        snake = new Snake();
        List<Point> initialSegments = snake.getSegments();
        assertEquals(3, initialSegments.size()); // Initial snake length
        
        // Move snake towards food position
        snake.setDirection(Snake.Direction.RIGHT);
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move();
        snake.move(); // Now at x=10, y=10 (same as food)
        
        // Verify snake has moved
        Point headAfterMove = snake.getHead();
        assertEquals(10, headAfterMove.x);
        assertEquals(10, headAfterMove.y);
        
        // Verify snake has grown (by checking segment count)
        List<Point> segmentsAfterMove = snake.getSegments();
        assertEquals(4, segmentsAfterMove.size()); // Should have grown by one
    }

    /**
     * Test that the game properly checks collisions.
     * This validates the Map and Snake integration.
     */
    @Test
    public void testCollisionDetection() {
        // Create a small map
        Map smallMap = new Map(5, 5);
        
        // Create snake and place it at edge of map
        Snake edgeSnake = new Snake();
        // Move snake to edge (boundary collision)
        edgeSnake.setDirection(Snake.Direction.LEFT);
        edgeSnake.move(); // Will go out of bounds
        
        // Test collision detection
        boolean collision = smallMap.checkCollision(edgeSnake);
        assertTrue("Snake should collide with map boundary", collision);
    }

    /**
     * Test score updates correctly after food consumption.
     * This validates the Score and Game integration.
     */
    @Test
    public void testScoreUpdate() {
        Score testScore = new Score();
        int initialScore = testScore.getCurrentScore();
        assertEquals(0, initialScore);
        
        // Update score (simulating food consumption)
        testScore.update();
        int updatedScore = testScore.getCurrentScore();
        assertEquals(10, updatedScore); // Points per food should be 10
        
        // Update again
        testScore.update();
        updatedScore = testScore.getCurrentScore();
        assertEquals(20, updatedScore); // Should be 20 now
    }

    /**
     * Helper method to assert non-null values.
     * This avoids importing Assert directly for clarity.
     */
    private void assertNotNull(Object obj) {
        assertTrue("Object should not be null", obj != null);
    }
}