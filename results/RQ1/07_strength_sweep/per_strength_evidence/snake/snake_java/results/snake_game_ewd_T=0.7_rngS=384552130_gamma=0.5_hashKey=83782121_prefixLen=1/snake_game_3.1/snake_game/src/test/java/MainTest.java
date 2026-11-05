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
 * Tests basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the game can be instantiated and started without exceptions.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Test that we can call start method without throwing exception
        assertDoesNotThrow(() -> game.start(), "Starting the game should not throw an exception");
    }

    /**
     * Test core rule: snake movement and growth after eating food.
     */
    @Test
    public void testSnakeGrowthAfterEatingFood() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Store initial length
        int initialLength = snake.getBody().size();
        
        // Simulate eating food by directly calling grow
        snake.grow();
        
        // Check that snake grew by one segment
        assertEquals(initialLength + 1, snake.getBody().size(), 
            "Snake should have grown by one segment after eating food");
    }

    /**
     * Test core rule: score increases when food is eaten.
     */
    @Test
    public void testScoreIncreasesWhenFoodEaten() {
        // Create a score instance
        Score score = new Score();
        
        // Store initial score
        int initialScore = score.getValue();
        
        // Update score (simulate eating food)
        score.update();
        
        // Check that score increased by one
        assertEquals(initialScore + 1, score.getValue(), 
            "Score should increase by one when food is eaten");
    }
}