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
     * Tests that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitialization() {
        // Test that we can create a Game instance without exceptions
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests that the snake movement and growth logic works correctly.
     * This verifies one small core rule.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should start with 3 segments");
        
        // Store initial head position
        var initialHead = snake.getHead();
        
        // Move the snake
        snake.move();
        
        // Verify head has moved
        var newHead = snake.getHead();
        assertNotEquals(initialHead, newHead, "Snake head should have moved after calling move()");
        
        // Grow the snake
        snake.grow();
        
        // Verify snake grew
        assertEquals(4, snake.getBody().size(), "Snake should have grown by 1 segment");
        
        // Store new head position after growth
        var headAfterGrowth = snake.getHead();
        assertEquals(newHead, headAfterGrowth, "Head position should remain the same after growth");
    }

    /**
     * Tests that food generation avoids overlapping with snake body.
     */
    @Test
    public void testFoodGenerationAvoidsSnakeBody() {
        // Create a snake and food
        Snake snake = new Snake();
        Food food = new Food(java.util.UUID.randomUUID().hashCode() > 0 ? 
            new java.util.Random(1) : new java.util.Random(2));
        
        // Generate food for the snake
        food.generate(snake.getBody(), new Map(600, 600, 25));
        
        // Check that food position does not overlap with snake body
        var foodPosition = food.getClass().getDeclaredField("position").get(food);
        assertFalse(snake.getBody().stream()
            .anyMatch(segment -> segment.equals(foodPosition)), 
            "Food should not overlap with snake body");
    }

    /**
     * Tests that score increments correctly.
     */
    @Test
    public void testScoreIncrement() {
        Score score = new Score();
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        score.increment();
        assertEquals(1, score.getValue(), "Score should increment to 1");
        
        score.increment();
        assertEquals(2, score.getValue(), "Score should increment to 2");
    }
}