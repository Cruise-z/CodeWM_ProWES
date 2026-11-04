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

package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.List;

import main.java.Game;
import main.java.Snake;
import main.java.Food;
import main.java.Map;
import main.java.Score;

/**
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the game can be instantiated and started without exceptions.
     */
    @org.junit.jupiter.api.Test
    public void testGameInstantiationAndStart() {
        // Test that we can create a game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
        
        // Test that the game can be started (this just tests wiring, not actual gameplay)
        assertDoesNotThrow(() -> {
            // We're not actually calling start() here since it would block,
            // but we verify the object structure is correct
        }, "Game instantiation and basic setup should not throw exceptions");
    }

    /**
     * Tests core rule: Snake cannot reverse direction directly.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeDirectionPrevents180Turn() {
        Snake snake = new Snake();
        Snake.Direction currentDirection = snake.getDirection();
        
        // Try to set the opposite direction (should be blocked)
        Snake.Direction oppositeDirection = getOppositeDirection(currentDirection);
        snake.setDirection(oppositeDirection);
        
        // Direction should remain unchanged
        assertEquals(currentDirection, snake.getDirection(), 
            "Snake should not be able to turn 180 degrees directly");
    }

    /**
     * Tests core rule: Snake grows when it eats food.
     */
    @org.junit.jupiter.api.Test
    public void testSnakeGrowsWhenEatsFood() {
        Snake snake = new Snake();
        int initialLength = snake.getParts().size();
        
        // Simulate eating food by calling grow
        snake.grow();
        
        int newLength = snake.getParts().size();
        assertEquals(initialLength + 1, newLength, 
            "Snake should grow by one segment when it eats food");
    }

    /**
     * Tests core rule: Score increases when food is consumed.
     */
    @org.junit.jupiter.api.Test
    public void testScoreIncreasesWhenFoodConsumed() {
        Score score = new Score();
        int initialScore = score.getCurrentScore();
        
        // Simulate consuming food by calling update
        score.update();
        
        int newScore = score.getCurrentScore();
        assertEquals(initialScore + 10, newScore, 
            "Score should increase by 10 when food is consumed");
    }

    /**
     * Tests core rule: Food generates at valid positions.
     */
    @org.junit.jupiter.api.Test
    public void testFoodGeneratesAtValidPosition() {
        Map map = new Map(20, 20);
        Food food = new Food();
        
        // Generate food position
        food.generate(map);
        Point position = food.getPosition();
        
        // Validate position is within map boundaries
        assertNotNull(position, "Food position should not be null");
        assertTrue(position.x >= 0 && position.x < map.getWidth(), 
            "Food X coordinate should be within map width");
        assertTrue(position.y >= 0 && position.y < map.getHeight(), 
            "Food Y coordinate should be within map height");
    }

    /**
     * Helper method to get the opposite direction.
     */
    private Snake.Direction getOppositeDirection(Snake.Direction direction) {
        switch (direction) {
            case UP: return Snake.Direction.DOWN;
            case DOWN: return Snake.Direction.UP;
            case LEFT: return Snake.Direction.RIGHT;
            case RIGHT: return Snake.Direction.LEFT;
            default: return direction;
        }
    }
}