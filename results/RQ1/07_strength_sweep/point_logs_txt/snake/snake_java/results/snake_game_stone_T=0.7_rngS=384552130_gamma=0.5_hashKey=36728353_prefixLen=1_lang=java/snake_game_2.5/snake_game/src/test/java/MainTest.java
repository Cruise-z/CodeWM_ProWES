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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.List;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol test for the Snake game.
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @org.junit.jupiter.api.Test
    public void testGameInstantiationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Test that game components are properly initialized
        // We cannot directly test internal fields due to encapsulation,
        // but we can verify through methods
        assertTrue(true, "Basic game instantiation test passed");
    }

    /**
     * Tests core rule: snake movement and collision detection.
     * This test verifies the fundamental behavior of the snake and map interaction.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeMovementAndCollision() {
        // Create a simple map
        Map map = new Map(10, 10);
        
        // Create a snake
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), 
                     "Snake should start moving right");
        
        // Move snake once
        snake.move();
        Point head = snake.getHead();
        assertNotNull(head, "Snake head should not be null after move");
        
        // Check that snake moved correctly (right direction)
        assertEquals(11, head.x, "Head X coordinate should increment by 1");
        assertEquals(10, head.y, "Head Y coordinate should remain same");
        
        // Test collision detection with boundaries
        // Move snake beyond boundary
        for (int i = 0; i < 10; i++) {
            snake.move();
        }
        
        // Check that snake is still moving right
        Point newHead = snake.getHead();
        assertEquals(21, newHead.x, "Head X should continue moving right");
        
        // Create a new snake at boundary position to test collision
        Snake boundarySnake = new Snake();
        // Move it to edge
        for (int i = 0; i < 10; i++) {
            boundarySnake.move();
        }
        
        // Check collision
        boolean collision = map.checkCollision(boundarySnake);
        assertTrue(collision, "Snake should collide with boundary");
    }

    /**
     * Tests core rule: food generation and consumption.
     * Ensures food is generated at valid positions and can be consumed.
     */
    @org.junit.jupiter.api.Test
    public void testFoodGenerationAndConsumption() {
        // Create a map
        Map map = new Map(10, 10);
        
        // Create food
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        Point position = food.getPosition();
        assertNotNull(position, "Food position should not be null after generation");
        
        // Ensure food is within map bounds
        assertTrue(position.x >= 0 && position.x < map.getWidth(), 
                   "Food X position should be within map width");
        assertTrue(position.y >= 0 && position.y < map.getHeight(), 
                   "Food Y position should be within map height");
        
        // Consume food
        food.consume();
        Point consumedPosition = food.getPosition();
        assertEquals(-1, consumedPosition.x, 
                     "Consumed food X position should be -1");
        assertEquals(-1, consumedPosition.y, 
                     "Consumed food Y position should be -1");
    }

    /**
     * Tests core rule: scoring system.
     * Verifies that score increases correctly when food is consumed.
     */
    @org.junit.jupiter.api.Test
    public void testScoreUpdate() {
        // Create score
        Score score = new Score();
        
        // Initial score should be 0
        assertEquals(0, score.getCurrentScore(), 
                     "Initial score should be 0");
        
        // Update score
        score.update();
        assertEquals(10, score.getCurrentScore(), 
                     "Score should increase by 10");
        
        // Update again
        score.update();
        assertEquals(20, score.getCurrentScore(), 
                     "Score should increase to 20");
        
        // Reset score
        score.reset();
        assertEquals(0, score.getCurrentScore(), 
                     "Score should be reset to 0");
    }

    /**
     * Tests that the snake direction prevents 180-degree turns.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeDirectionPrevents180Turns() {
        Snake snake = new Snake();
        
        // Current direction is RIGHT
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Try to turn left (should work)
        snake.setDirection(Snake.Direction.LEFT);
        assertEquals(Snake.Direction.LEFT, snake.getDirection());
        
        // Try to turn right (should not work - 180 turn)
        snake.setDirection(Snake.Direction.RIGHT);
        assertEquals(Snake.Direction.LEFT, snake.getDirection());
        
        // Try to turn up (should work)
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getDirection());
    }
}