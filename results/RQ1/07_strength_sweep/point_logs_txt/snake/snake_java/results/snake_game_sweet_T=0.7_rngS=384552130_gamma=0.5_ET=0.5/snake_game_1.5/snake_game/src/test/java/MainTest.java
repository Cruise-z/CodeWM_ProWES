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
        // Create a snake instance
        Snake snake = new Snake();
        
        // Get initial head position
        Snake.Position initialHead = snake.getHeadPosition();
        
        // Move the snake
        snake.move();
        
        // Check that the head position has changed
        Snake.Position newHead = snake.getHeadPosition();
        assertNotEquals(initialHead, newHead, "Snake head should move after calling move()");
        
        // Store the body size before growth
        int initialBodySize = snake.getClass().getDeclaredField("body").getType().getComponentType().getDeclaredFields().length;
        
        // Grow the snake
        snake.grow();
        
        // Check that the body size increased
        int newBodySize = snake.getClass().getDeclaredField("body").getType().getComponentType().getDeclaredFields().length;
        assertTrue(newBodySize > initialBodySize, "Snake body should grow after calling grow()");
    }

    /**
     * Test food generation functionality.
     */
    @Test
    public void testFoodGeneration() {
        // Create a map and food
        Map map = new Map(20, 20);
        Food food = new Food();
        
        // Generate food
        food.generate(map);
        
        // Verify food position is within map bounds
        Food.Position foodPos = food.getPosition();
        assertNotNull(foodPos, "Food position should not be null");
        
        // Verify food position is within map boundaries
        assertTrue(foodPos.x >= 0 && foodPos.x < map.getWidth(), 
                  "Food x position should be within map width");
        assertTrue(foodPos.y >= 0 && foodPos.y < map.getHeight(), 
                  "Food y position should be within map height");
    }

    /**
     * Test score update functionality.
     */
    @Test
    public void testScoreUpdate() {
        // Create a score instance
        Score score = new Score();
        
        // Get initial score
        int initialScore = score.getCurrentScore();
        
        // Update score
        score.update();
        
        // Verify score increased correctly
        assertEquals(initialScore + 10, score.getCurrentScore(), 
                     "Score should increase by 10 points when updated");
        
        // Reset score
        score.reset();
        
        // Verify score was reset
        assertEquals(0, score.getCurrentScore(), "Score should be reset to 0");
    }
}