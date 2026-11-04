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
 * Protocol-level test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main method can be called without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // Simply calling main method to verify it doesn't throw exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test the basic functionality of the Score class.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdate() {
        Score score = new Score();
        assertEquals(0, score.getScore(), "Initial score should be 0");

        score.update();
        assertEquals(1, score.getScore(), "Score should be 1 after one update");

        score.update();
        assertEquals(2, score.getScore(), "Score should be 2 after two updates");
    }

    /**
     * Test the basic functionality of the Snake class.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovement() {
        Snake snake = new Snake();
        assertEquals(3, snake.getLength(), "Initial snake length should be 3");

        // Store initial positions
        int initialHeadX = snake.getX(0);
        int initialHeadY = snake.getY(0);

        // Move the snake
        snake.move();

        // Head should have moved right (default direction)
        assertEquals(initialHeadX + 25, snake.getX(0), "Head X coordinate should increase by 25");
        assertEquals(initialHeadY, snake.getY(0), "Head Y coordinate should remain the same");
    }

    /**
     * Test the basic functionality of the Food class.
     * This verifies one small core rule.
     */
    @Test
    public void testFoodGeneration() {
        Snake snake = new Snake();
        Map map = new Map();
        Food food = new Food();

        // Generate food
        food.generate(snake, map);

        // Food coordinates should be within map boundaries
        assertTrue(food.getX() >= 0, "Food X coordinate should be non-negative");
        assertTrue(food.getY() >= 0, "Food Y coordinate should be non-negative");
        assertTrue(food.getX() < map.getWidth(), "Food X coordinate should be less than map width");
        assertTrue(food.getY() < map.getHeight(), "Food Y coordinate should be less than map height");
    }
}