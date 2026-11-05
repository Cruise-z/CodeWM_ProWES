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
     * Test the basic functionality of the Snake entity.
     * This validates one small core rule: snake movement and direction change.
     */
    @Test
    public void testSnakeMovementAndDirection() {
        // Arrange
        Snake snake = new Snake();
        
        // Initial state
        assertEquals(3, snake.getLength(), "Snake should start with initial length of 3");
        assertEquals(Snake.Direction.RIGHT, snake.getDirection(), "Snake should initially face right");
        
        // Act - Move snake
        snake.move();
        
        // Assert - Check position changed correctly
        assertEquals(3, snake.getLength(), "Snake length should remain unchanged after moving");
        assertEquals(275, snake.getX(0), "Head X coordinate should decrease by 25 units");
        assertEquals(300, snake.getY(0), "Head Y coordinate should remain unchanged");
        
        // Act - Change direction and move
        snake.setDirection(Snake.Direction.UP);
        snake.move();
        
        // Assert - Check direction change worked
        assertEquals(Snake.Direction.UP, snake.getDirection(), "Snake direction should be updated");
        assertEquals(275, snake.getX(0), "Head X coordinate should remain unchanged");
        assertEquals(275, snake.getY(0), "Head Y coordinate should decrease by 25 units");
    }

    /**
     * Test the basic functionality of the Food entity.
     * Validates that food can be generated and consumed.
     */
    @Test
    public void testFoodGenerationAndConsumption() {
        // Arrange
        Snake snake = new Snake();
        Food food = new Food();
        Map map = new Map();
        
        // Generate food at a known position
        food.generate(snake, map);
        
        // Act - Consume food
        boolean consumed = food.consume(snake);
        
        // Assert
        assertTrue(consumed, "Food should be consumed when snake head is at food position");
    }

    /**
     * Test the basic functionality of the Score entity.
     * Validates that score updates correctly when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Arrange
        Score score = new Score();
        
        // Initial state
        assertEquals(0, score.getScore(), "Score should start at 0");
        
        // Act - Update score
        score.update();
        
        // Assert
        assertEquals(1, score.getScore(), "Score should increment by 1 after update");
    }

    /**
     * Test the basic functionality of the Map entity.
     * Validates collision detection works for boundaries.
     */
    @Test
    public void testMapCollisionDetection() {
        // Arrange
        Snake snake = new Snake();
        Map map = new Map();
        
        // Move snake to boundary
        snake.setDirection(Snake.Direction.LEFT);
        snake.move(); // This should move snake head to -25, which is outside the left boundary
        
        // Act & Assert
        assertTrue(map.checkCollision(snake), "Should detect collision with boundary");
    }
}