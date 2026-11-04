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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol test for the Snake game.
 * This test validates basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Arrange
        Game game = new Game();
        
        // Act & Assert
        assertDoesNotThrow(() -> game.start(), "Game should start without throwing exceptions");
    }

    /**
     * Test that snake movement works correctly.
     */
    @Test
    public void testSnakeMovement() {
        // Arrange
        Snake snake = new Snake();
        
        // Store initial position
        int initialX = snake.getX(0);
        int initialY = snake.getY(0);
        
        // Act
        snake.move();
        
        // Assert
        // Snake should have moved right by default
        assertEquals(initialX + 25, snake.getX(0), "Snake head should move right by 25 units");
        assertEquals(initialY, snake.getY(0), "Snake head should not change Y coordinate when moving right");
    }

    /**
     * Test that snake growth works correctly.
     */
    @Test
    public void testSnakeGrowth() {
        // Arrange
        Snake snake = new Snake();
        int initialLength = snake.getLength();
        
        // Act
        snake.grow();
        
        // Assert
        assertEquals(initialLength + 1, snake.getLength(), "Snake should grow by one unit");
    }

    /**
     * Test that food generation produces valid positions.
     */
    @Test
    public void testFoodGeneration() {
        // Arrange
        Snake snake = new Snake();
        Map map = new Map();
        Food food = new Food();
        
        // Act
        food.generate(snake, map);
        
        // Assert
        // Food position should be within map boundaries
        assertTrue(food.getX() >= 0, "Food X coordinate should be non-negative");
        assertTrue(food.getY() >= 0, "Food Y coordinate should be non-negative");
        assertTrue(food.getX() < map.getWidth(), "Food X coordinate should be less than map width");
        assertTrue(food.getY() < map.getHeight(), "Food Y coordinate should be less than map height");
    }

    /**
     * Test that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Arrange
        Score score = new Score();
        int initialScore = score.getScore();
        
        // Act
        score.update();
        
        // Assert
        assertEquals(initialScore + 1, score.getScore(), "Score should increase by 1");
    }
}