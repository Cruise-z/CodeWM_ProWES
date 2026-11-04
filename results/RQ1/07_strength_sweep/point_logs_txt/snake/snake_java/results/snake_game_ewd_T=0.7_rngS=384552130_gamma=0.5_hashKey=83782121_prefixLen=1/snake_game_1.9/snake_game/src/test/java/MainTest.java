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
 * This test ensures basic runtime wiring and validates one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main entry point can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainEntryPoint() {
        // Just ensure the main method can be called without throwing exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Tests core game rule: snake cannot turn 180 degrees.
     * This validates a fundamental game mechanic.
     */
    @Test
    public void testSnakeCannotTurn180Degrees() {
        // Create a snake instance
        Snake snake = new Snake();
        
        // Set initial direction to RIGHT
        snake.setDirection(java.awt.event.KeyEvent.VK_RIGHT);
        
        // Try to turn left (180 degree turn) - should not change direction
        snake.setDirection(java.awt.event.KeyEvent.VK_LEFT);
        
        // Verify direction hasn't changed
        assertEquals(Snake.Direction.RIGHT, snake.getDirection());
        
        // Try to turn up - should change direction
        snake.setDirection(java.awt.event.KeyEvent.VK_UP);
        assertEquals(Snake.Direction.UP, snake.getDirection());
    }
}