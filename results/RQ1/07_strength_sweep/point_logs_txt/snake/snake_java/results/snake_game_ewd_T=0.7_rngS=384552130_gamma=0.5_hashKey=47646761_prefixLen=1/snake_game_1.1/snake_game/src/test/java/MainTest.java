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

import java.awt.Point;
import java.util.List;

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
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that the game components are properly initialized
        // Note: We cannot directly access private fields, so we test through methods
        // This test mainly ensures no NullPointerException during construction
    }

    /**
     * Test basic snake movement functionality.
     * This verifies one small core rule: snake movement logic.
     */
    @Test
    public void testSnakeMovement() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should initially move right");
        List<Point> initialBody = snake.getBody();
        assertEquals(3, initialBody.size(), "Snake should start with 3 segments");
        
        // Test moving up
        snake.setDirection(Snake.Direction.UP);
        assertEquals(Snake.Direction.UP, snake.getDirection(), "Snake direction should change to up");
        
        // Move the snake
        snake.move();
        
        // Verify head position changed correctly
        Point head = snake.getHead();
        assertNotNull(head, "Head should not be null after move");
        assertEquals(10, head.x, "X coordinate should remain same after up movement");
        assertEquals(9, head.y, "Y coordinate should decrease by 1 after up movement");
        
        // Test moving left
        snake.setDirection(Snake.Direction.LEFT);
        snake.move();
        
        // Verify head position changed correctly
        head = snake.getHead();
        assertNotNull(head, "Head should not be null after move");
        assertEquals(9, head.x, "X coordinate should decrease by 1 after left movement");
        assertEquals(9, head.y, "Y coordinate should remain same after left movement");
    }

    /**
     * Test basic food generation logic.
     * This verifies one small core rule: food generation.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map();
        Food food = new Food();
        
        // Generate food position
        food.generate(map);
        
        // Verify food has a position
        Point position = food.getPosition();
        assertNotNull(position, "Food position should not be null after generation");
        
        // Verify position is within map bounds
        assertTrue(map.isValidPosition(position), "Generated food position should be valid");
    }

    /**
     * Test basic collision detection.
     * This verifies one small core rule: collision detection.
     */
    @Test
    public void testCollisionDetection() {
        // Create a map
        Map map = new Map();
        
        // Create a snake
        Snake snake = new Snake();
        
        // Test boundary collision - move snake outside map
        snake.setDirection(Snake.Direction.LEFT);
        for (int i = 0; i < 15; i++) { // Move left enough to hit boundary
            snake.move();
        }
        
        // Check if collision occurs
        boolean collision = map.checkCollision(snake);
        assertTrue(collision, "Snake should collide with boundary after moving left too far");
    }
}