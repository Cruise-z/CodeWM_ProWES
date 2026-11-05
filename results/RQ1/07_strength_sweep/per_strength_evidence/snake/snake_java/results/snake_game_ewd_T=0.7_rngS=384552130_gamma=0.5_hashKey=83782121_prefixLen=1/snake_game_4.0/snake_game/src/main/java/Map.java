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

import java.awt.*;
import java.util.List;

/**
 * Map represents the game map and handles collision detection.
 * It checks for collisions between the snake and the boundaries of the map.
 */
public class Map {
    private static final int BOARD_WIDTH;
    private static final int BOARD_HEIGHT;
    private static final int UNIT_SIZE;
    
    static {
        BOARD_WIDTH = 600;
        BOARD_HEIGHT = 600;
        UNIT_SIZE = 25;
    }
    
    /**
     * Constructs a new Map instance with specified dimensions and unit size.
     *
     * @param boardWidth the width of the game board
     * @param boardHeight the height of the game board
     * @param unitSize the size of each unit on the board
     */
    public Map(int boardWidth, int boardHeight, int unitSize) {
        // Store parameters if needed for future extensions
        // Currently using static constants for simplicity
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     *
     * @param snake the snake to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Point head = snake.getHead();
        
        // Check if head is outside the board boundaries
        if (head.x < 0 || head.x >= BOARD_WIDTH / UNIT_SIZE || 
            head.y < 0 || head.y >= BOARD_HEIGHT / UNIT_SIZE) {
            return true;
        }
        
        // Check if snake collides with itself
        List<Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}