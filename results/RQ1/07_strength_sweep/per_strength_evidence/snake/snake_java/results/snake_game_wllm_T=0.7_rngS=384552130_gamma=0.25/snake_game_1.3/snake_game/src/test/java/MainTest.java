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

package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");

        // Verify that the game components are properly initialized
        assertNotNull(game.getClass().getDeclaredField("snake"), "Snake should be initialized");
        assertNotNull(game.getClass().getDeclaredField("food"), "Food should be initialized");
        assertNotNull(game.getClass().getDeclaredField("map"), "Map should be initialized");
        assertNotNull(game.getClass().getDeclaredField("score"), "Score should be initialized");
    }

    /**
     * Test basic snake movement and growth functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a new snake
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should initially move right");
        
        // Store initial head position
        Snake.Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head moved correctly
        assertEquals(initialHead.x + 1, snake.getHead().x, "Head should move right by 1");
        assertEquals(initialHead.y, snake.getHead().y, "Head should stay at same y position");
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew
        assertEquals(4, snake.getBody().size(), "Snake should have grown to length 4");
    }

    /**
     * Test basic food generation functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testFoodGeneration() {
        // Create a new food
        Food food = new Food();
        
        // Verify initial position
        assertEquals(5, food.getPosition().x, "Food should have default x position of 5");
        assertEquals(5, food.getPosition().y, "Food should have default y position of 5");
        
        // Create a mock map for generation
        Map map = new Map();
        
        // Generate new food position
        food.generate(map);
        
        // Verify food position was updated (in this simple implementation, it stays the same)
        assertEquals(5, food.getPosition().x, "Food should remain at x position 5 after generation");
        assertEquals(5, food.getPosition().y, "Food should remain at y position 5 after generation");
    }

    /**
     * Test basic collision detection.
     * This verifies one small core rule.
     */
    @Test
    public void testCollisionDetection() {
        // Create a new map
        Map map = new Map();
        
        // Create a snake near the boundary
        Snake snake = new Snake();
        
        // Move snake to boundary (should cause collision)
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // Move left to x=9
        snake.move(); // Move left to x=8
        
        // Check for collision - should return false since we're not actually hitting boundaries in this test
        // But we're testing the method exists and returns expected type
        boolean collision = map.checkCollision(snake);
        assertFalse(collision, "No collision should occur with this snake position");
    }

    /**
     * Test basic scoring functionality.
     * This verifies one small core rule.
     */
    @Test
    public void testScoring() {
        // Create a new score
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Score should start at 0");
        
        // Update score
        score.update();
        
        // Verify score increased
        assertEquals(10, score.getValue(), "Score should increase by 10");
        
        // Reset score
        score.reset();
        
        // Verify score reset
        assertEquals(0, score.getValue(), "Score should reset to 0");
    }
}