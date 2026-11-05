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

/**
 * Map class represents the game map and handles collision detection.
 * It checks if snake segments collide with boundaries or itself.
 */
public class Map {
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 600;
    private static final int UNIT_SIZE = 25;

    /**
     * Checks for collisions between the snake and game boundaries or itself.
     * 
     * @param snake The snake object to check collisions for
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check if head collides with body
        for (int i = snake.getLength(); i > 0; i--) {
            if ((snake.getX()[0] == snake.getX()[i]) && (snake.getY()[0] == snake.getY()[i])) {
                return true;
            }
        }

        // Check if head touches left border
        if (snake.getX()[0] < 0) {
            return true;
        }

        // Check if head touches right border
        if (snake.getX()[0] >= BOARD_WIDTH) {
            return true;
        }

        // Check if head touches top border
        if (snake.getY()[0] < 0) {
            return true;
        }

        // Check if head touches bottom border
        if (snake.getY()[0] >= BOARD_HEIGHT) {
            return true;
        }

        return false;
    }
}