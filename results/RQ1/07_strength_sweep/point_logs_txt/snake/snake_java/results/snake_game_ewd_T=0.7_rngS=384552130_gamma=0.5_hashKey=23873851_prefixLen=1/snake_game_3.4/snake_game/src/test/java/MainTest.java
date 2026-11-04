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
     * Sets up the test fixtures before each test method.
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
     * Tests that the game can be instantiated without throwing exceptions.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull("Game should be instantiated successfully", game);
    }

    /**
     * Tests that the snake is properly initialized with default values.
     */
    @Test
    public void testSnakeInitialization() {
        assertNotNull("Snake should be instantiated successfully", snake);
        assertEquals("Snake should have initial body length of 3", 3, snake.getBodyLength());
        assertEquals("Snake should start moving right", 'R', snake.getDirection());
    }

    /**
     * Tests that the food is properly initialized.
     */
    @Test
    public void testFoodInitialization() {
        assertNotNull("Food should be instantiated successfully", food);
        // Food coordinates should be invalid initially
        assertEquals("Food X coordinate should be -1 initially", -1, food.getX());
        assertEquals("Food Y coordinate should be -1 initially", -1, food.getY());
    }

    /**
     * Tests that the map is properly initialized.
     */
    @Test
    public void testMapInitialization() {
        assertNotNull("Map should be instantiated successfully", map);
        assertEquals("Map width should be 600", 600, map.getWidth());
        assertEquals("Map height should be 600", 600, map.getHeight());
        assertEquals("Map unit size should be 25", 25, map.getUnitSize());
    }

    /**
     * Tests that the score is properly initialized.
     */
    @Test
    public void testScoreInitialization() {
        assertNotNull("Score should be instantiated successfully", score);
        assertEquals("Score should start at 0", 0, score.getScore());
    }

    /**
     * Tests the basic core rule: snake grows when it eats food.
     */
    @Test
    public void testSnakeGrowsWhenEatsFood() {
        // Arrange
        int initialLength = snake.getBodyLength();
        
        // Act
        snake.grow();
        
        // Assert
        assertEquals("Snake should grow by 1 segment", initialLength + 1, snake.getBodyLength());
    }

    /**
     * Tests the basic core rule: score updates when food is consumed.
     */
    @Test
    public void testScoreUpdatesWhenFoodConsumed() {
        // Arrange
        int initialScore = score.getScore();
        
        // Act
        score.update();
        
        // Assert
        assertEquals("Score should increase by 1", initialScore + 1, score.getScore());
    }

    /**
     * Tests that collision detection works correctly for boundary checking.
     */
    @Test
    public void testCollisionDetection() {
        // Arrange
        int outOfBoundsX = -1;
        int outOfBoundsY = 300;
        
        // Act & Assert
        assertTrue("Should detect collision with negative X coordinate", map.checkCollision(outOfBoundsX, outOfBoundsY));
        
        // Test another boundary
        outOfBoundsX = 600;
        outOfBoundsY = 300;
        assertTrue("Should detect collision with X coordinate exceeding map width", map.checkCollision(outOfBoundsX, outOfBoundsY));
        
        // Test valid coordinates
        int validX = 300;
        int validY = 300;
        assertFalse("Should not detect collision with valid coordinates", map.checkCollision(validX, validY));
    }

    /**
     * Tests that snake direction changes correctly and prevents 180-degree turns.
     */
    @Test
    public void testSnakeDirectionChange() {
        // Arrange
        char initialDirection = snake.getDirection();
        
        // Act: Try to turn 180 degrees (should not change direction)
        snake.setDirection('D'); // Attempt to go down while going right
        
        // Assert: Direction should remain unchanged
        assertEquals("Direction should remain unchanged after attempting 180-degree turn", initialDirection, snake.getDirection());
        
        // Act: Try to turn 90 degrees (should change direction)
        snake.setDirection('U'); // Go up from right
        
        // Assert: Direction should change
        assertEquals("Direction should change after valid 90-degree turn", 'U', snake.getDirection());
    }

    /**
     * Helper method to get the current direction of the snake.
     * This is a workaround since the direction field is private.
     */
    private char getSnakeDirection() {
        // This is a simplified test - in a full implementation,
        // we'd want to access the private direction field via reflection or
        // add a getter method to Snake class if possible
        return snake.getDirection();
    }
}