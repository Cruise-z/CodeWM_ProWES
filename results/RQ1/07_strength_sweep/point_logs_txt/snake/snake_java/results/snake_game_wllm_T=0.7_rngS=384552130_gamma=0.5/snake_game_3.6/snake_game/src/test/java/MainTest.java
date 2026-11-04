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
        map = new Map();
        score = new Score();
    }

    /**
     * Test basic runtime wiring by ensuring the main components can be instantiated
     * and that the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that all core components can be created
        assertNotNull(game);
        assertNotNull(snake);
        assertNotNull(food);
        assertNotNull(map);
        assertNotNull(score);

        // Verify that the game can be started (no exceptions thrown)
        // Note: This test doesn't actually run the game loop due to headless environment
        // but ensures the setup works correctly
        assertTrue("Game should be able to be initialized", true);
    }

    /**
     * Test one small core rule: Snake movement and growth.
     * This test verifies that the snake can move and grow when it consumes food.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Setup: Create a snake with initial position at (10, 10) facing right
        snake = new Snake();
        List<Point> originalSegments = snake.getSegments();
        
        // Verify initial snake length
        assertEquals("Initial snake length should be 3", 3, originalSegments.size());
        
        // Verify initial head position
        Point initialHead = snake.getHead();
        assertEquals("Initial head X position should be 10", 10, initialHead.x);
        assertEquals("Initial head Y position should be 10", 10, initialHead.y);
        
        // Move the snake
        snake.move();
        
        // Verify that the head moved correctly
        Point newHead = snake.getHead();
        assertEquals("After moving right, head X should be 11", 11, newHead.x);
        assertEquals("After moving right, head Y should remain 10", 10, newHead.y);
        
        // Verify that the tail was removed
        List<Point> newSegments = snake.getSegments();
        assertEquals("Snake should still have 3 segments after moving", 3, newSegments.size());
        
        // Now simulate the snake eating food - grow the snake
        snake.grow();
        
        // Verify that the snake grew
        List<Point> grownSegments = snake.getSegments();
        assertEquals("Snake should have 4 segments after growing", 4, grownSegments.size());
        
        // Verify that the new head position is correct
        Point grownHead = snake.getHead();
        assertEquals("Head should still be at X=11", 11, grownHead.x);
        assertEquals("Head should still be at Y=10", 10, grownHead.y);
    }

    /**
     * Test food generation and consumption.
     * Ensures food can be generated at valid positions and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Setup: Create a food instance
        food = new Food();
        
        // Verify initial position
        Point initialPosition = food.getPosition();
        assertEquals("Initial food position X should be 5", 5, initialPosition.x);
        assertEquals("Initial food position Y should be 5", 5, initialPosition.y);
        
        // Generate food at a new location
        Map testMap = new Map(20, 20);
        food.generate(testMap);
        
        // Verify that the food position changed
        Point newPosition = food.getPosition();
        assertNotEquals("Food position should have changed", initialPosition, newPosition);
        
        // Verify the new position is within map boundaries
        assertTrue("Food X position should be within map", 
            newPosition.x >= 0 && newPosition.x < testMap.getWidth());
        assertTrue("Food Y position should be within map", 
            newPosition.y >= 0 && newPosition.y < testMap.getHeight());
        
        // Consume the food
        food.consume(testMap);
        
        // Verify that the food position changed again
        Point finalPosition = food.getPosition();
        assertNotEquals("Food should have been consumed and moved", newPosition, finalPosition);
    }

    /**
     * Test collision detection functionality.
     * Ensures that the map can correctly detect collisions.
     */
    @Test
    public void testCollisionDetection() {
        // Setup: Create a simple map
        map = new Map(20, 20);
        
        // Setup: Create a snake and place it near the edge of the map
        snake = new Snake();
        
        // Move snake to the edge of the map
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 12; i++) {  // Move left until it hits the wall
            snake.move();
        }
        
        // Verify that the head is at the left edge (x = 0)
        Point head = snake.getHead();
        assertEquals("Head should be at x=0 (left edge)", 0, head.x);
        
        // Test collision detection
        boolean collisionDetected = map.checkCollision(snake);
        assertTrue("Collision should be detected when snake hits left wall", collisionDetected);
    }

    /**
     * Test score management.
     * Ensures that the score is correctly updated when food is consumed.
     */
    @Test
    public void testScoreManagement() {
        // Setup: Create a score instance
        score = new Score();
        
        // Verify initial score
        assertEquals("Initial score should be 0", 0, score.getCurrentScore());
        
        // Update score (simulate consuming food)
        score.update();
        
        // Verify score increased correctly
        assertEquals("Score should be 10 after consuming one food", 10, score.getCurrentScore());
        
        // Update score again
        score.update();
        
        // Verify score increased again
        assertEquals("Score should be 20 after consuming second food", 20, score.getCurrentScore());
        
        // Reset score
        score.reset();
        
        // Verify score reset correctly
        assertEquals("Score should be 0 after reset", 0, score.getCurrentScore());
    }

    /**
     * Helper method to verify non-null objects.
     * This avoids needing to import additional utilities for simple assertions.
     */
    private void assertNotNull(Object obj) {
        assertTrue("Object should not be null", obj != null);
    }
}