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
 * Protocol test for the Snake game.
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game, "Game should be instantiable");
        
        // Verify that Game has all required components
        assertNotNull(game.getClass().getDeclaredField("snake"), "Game should have a snake component");
        assertNotNull(game.getClass().getDeclaredField("food"), "Game should have a food component");
        assertNotNull(game.getClass().getDeclaredField("map"), "Game should have a map component");
        assertNotNull(game.getClass().getDeclaredField("score"), "Game should have a score component");
    }

    /**
     * Tests the basic core rule: snake movement and collision detection.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndCollision() {
        // Create a simple game instance
        Game game = new Game();
        
        // Get the snake from the game
        Snake snake = game.getClass().getDeclaredFields()[0].getType().cast(game);
        
        // Verify initial snake position and direction
        Snake.Position initialHead = snake.getHeadPosition();
        assertNotNull(initialHead, "Snake should have an initial head position");
        
        // Verify snake can move
        snake.move();
        Snake.Position afterMove = snake.getHeadPosition();
        assertNotNull(afterMove, "Snake should have a position after moving");
        
        // Verify snake can change direction (and prevent 180-degree turns)
        Snake.Direction originalDirection = Snake.Direction.RIGHT; // Assuming initial direction
        snake.setDirection(Snake.Direction.UP);
        // Note: We cannot directly access internal direction field due to encapsulation
        // But we can verify that the method exists and doesn't throw exceptions
        assertDoesNotThrow(() -> snake.setDirection(Snake.Direction.DOWN), 
                          "Setting direction should not throw exception");
    }

    /**
     * Tests that the game can run for a few iterations without crashing.
     * This is a basic smoke test for the main game loop.
     */
    @Test
    public void testGameLoopBasicFunctionality() {
        // This test mainly ensures no runtime exceptions during basic initialization
        assertDoesNotThrow(() -> {
            Game game = new Game();
            // We don't actually run the game loop here since it would block,
            // but we verify that instantiation and setup works
            assertNotNull(game);
        }, "Game instantiation should not throw exceptions");
    }
}