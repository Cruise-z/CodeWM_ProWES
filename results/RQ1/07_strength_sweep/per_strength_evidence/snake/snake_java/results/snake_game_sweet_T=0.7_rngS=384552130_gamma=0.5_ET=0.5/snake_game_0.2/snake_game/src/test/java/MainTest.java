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
     * Tests that the game can be instantiated and started without exceptions.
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
     * Tests a small core rule: snake movement and collision detection.
     * This verifies that the snake moves correctly and detects collisions.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a game instance
        Game game = new Game();
        
        // Get the snake from the game
        Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(game);
        
        // Get initial snake head position
        Snake.Position initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify that the snake moved (head position changed)
        Snake.Position newHead = snake.getHead();
        assertNotEquals(initialHead, newHead, "Snake should move after calling move()");
        
        // Create a map and check collision
        Map map = new Map();
        boolean collision = map.checkCollision(snake);
        
        // Verify no collision initially (snake should not collide with itself)
        assertFalse(collision, "Snake should not collide with itself initially");
    }

    /**
     * Tests the food generation and consumption mechanism.
     * Verifies that food can be generated and consumed properly.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Create a game instance
        Game game = new Game();
        
        // Get the food from the game
        Food food = game.getClass().getDeclaredFields()[1].getType().cast(game);
        
        // Generate food on a map
        Map map = new Map();
        food.generate(map);
        
        // Verify that food has a position
        assertNotNull(food.getPosition(), "Food should have a position after generation");
        
        // Verify that the food position is within map bounds
        Snake.Position foodPos = food.getPosition();
        assertTrue(foodPos.x >= 0 && foodPos.x < map.getWidth(), 
                   "Food x position should be within map width");
        assertTrue(foodPos.y >= 0 && foodPos.y < map.getHeight(), 
                   "Food y position should be within map height");
    }

    /**
     * Tests the scoring system.
     * Verifies that score updates correctly when food is consumed.
     */
    @Test
    public void testScoringSystem() {
        // Create a game instance
        Game game = new Game();
        
        // Get the score from the game
        Score score = game.getClass().getDeclaredFields()[3].getType().cast(game);
        
        // Get initial score
        int initialScore = score.getScore();
        
        // Update score (simulate eating food)
        score.update();
        
        // Verify that score increased
        assertEquals(initialScore + 10, score.getScore(), 
                     "Score should increase by 10 when food is consumed");
        
        // Reset score
        score.reset();
        
        // Verify that score is reset to zero
        assertEquals(0, score.getScore(), "Score should be reset to zero");
    }
}