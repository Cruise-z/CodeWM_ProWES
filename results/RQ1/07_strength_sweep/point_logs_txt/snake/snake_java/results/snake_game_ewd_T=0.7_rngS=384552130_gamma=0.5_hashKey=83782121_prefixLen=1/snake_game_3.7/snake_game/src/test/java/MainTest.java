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
     * Tests that the main entry point can be invoked without exceptions.
     */
    @Test
    public void testMainEntryPoint() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing exceptions. It verifies the basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests that the core game logic components can be instantiated and used correctly.
     * Specifically tests the snake movement and growth functionality.
     */
    @Test
    public void testSnakeMovementAndGrowth() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Verify initial state
        assertEquals(3, snake.getBody().size(), "Snake should have initial length of 3");
        assertEquals(Direction.RIGHT, snake.getDirection(), "Snake should initially move right");
        
        // Test movement
        snake.move();
        Point headBefore = snake.getHead();
        snake.move();
        Point headAfter = snake.getHead();
        
        // Verify head moved correctly
        assertEquals(headBefore.x + 1, headAfter.x, "Head should move right by 1 unit");
        assertEquals(headBefore.y, headAfter.y, "Head should stay on same y level");
        
        // Test growth
        snake.grow();
        assertEquals(4, snake.getBody().size(), "Snake should have grown to length 4");
        
        // Reset and verify state
        snake.reset();
        assertEquals(3, snake.getBody().size(), "Snake should reset to initial length of 3");
        assertEquals(Direction.RIGHT, snake.getDirection(), "Snake should reset to initial direction");
    }

    /**
     * Tests that the food generation works correctly.
     */
    @Test
    public void testFoodGeneration() {
        // Create food instance with mock parameters
        java.util.Random random = new java.util.Random(123); // Fixed seed for reproducibility
        Food food = new Food(random, 25, 600, 600);
        
        // Generate food at specific location
        food.generate(25, 600, 600);
        
        // Verify food was generated
        assertNotNull(food.getPosition(), "Food should have a position after generation");
    }

    /**
     * Tests that the score system works correctly.
     */
    @Test
    public void testScoreSystem() {
        Score score = new Score();
        
        // Verify initial score
        assertEquals(0, score.getValue(), "Initial score should be 0");
        
        // Update score
        score.update();
        assertEquals(1, score.getValue(), "Score should increase to 1 after update");
        
        // Reset score
        score.reset();
        assertEquals(0, score.getValue(), "Score should reset to 0");
    }

    /**
     * Tests that the map collision detection works correctly.
     */
    @Test
    public void testMapCollisionDetection() {
        Map map = new Map(600, 600, 25);
        Snake snake = new Snake();
        
        // Test collision with boundaries (should not collide at start)
        assertFalse(map.checkCollision(snake), "Snake should not collide with boundaries initially");
        
        // Move snake outside bounds to trigger collision
        snake.setDirection(Direction.LEFT);
        snake.move();
        snake.move();
        
        // Should now collide with left boundary
        assertTrue(map.checkCollision(snake), "Snake should collide with left boundary after moving left twice");
    }
}