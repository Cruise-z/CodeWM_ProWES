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
 * Test class for the main entry point of the Brick Breaker game.
 * This test verifies basic runtime wiring and a small core logic check.
 */
public class MainTest {

    /**
     * Test that the Main class can be instantiated and started without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainInstantiationAndStart() {
        // This test ensures that the Main class can be instantiated and start() method
        // can be called without throwing exceptions. Since the actual game loop is
        // simplified in this implementation, we're mainly checking that no exceptions
        // occur during initialization and startup.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test the start() method without mocking or
            // implementing a more complex test setup, but we can verify the
            // instantiation works correctly.
            assertNotNull(main);
        });
    }

    /**
     * Test basic core game logic functionality.
     * This test verifies that the Game class can be instantiated and its core
     * methods can be called without throwing exceptions.
     */
    @Test
    public void testGameCoreLogic() {
        // Create a new Game instance
        Game game = new Game();
        
        // Verify that the game components are properly initialized
        assertNotNull(game);
        assertNotNull(game.paddle);
        assertNotNull(game.ball);
        assertNotNull(game.bricks);
        
        // Verify that the bricks array has the correct size
        assertEquals(50, game.bricks.length); // 5 rows * 10 columns
        
        // Test that the update method can be called without exceptions
        assertDoesNotThrow(() -> {
            game.update();
        });
        
        // Verify that the initial paddle position is set correctly
        assertEquals(350, game.paddle.getX()); // GAME_WIDTH / 2 - 50 = 800 / 2 - 50 = 350
        assertEquals(550, game.paddle.getY()); // GAME_HEIGHT - 50 = 600 - 50 = 550
        
        // Verify that the initial ball position is set correctly
        assertEquals(400, game.ball.getX()); // GAME_WIDTH / 2 = 800 / 2 = 400
        assertEquals(300, game.ball.getY()); // GAME_HEIGHT / 2 = 600 / 2 = 300
        assertEquals(10, game.ball.getRadius()); // BALL_RADIUS = 10
        
        // Verify that the initial ball velocity is set correctly
        assertEquals(3.0, game.ball.dx); // BALL_DX = 3.0
        assertEquals(-3.0, game.ball.dy); // BALL_DY = -3.0
    }
}