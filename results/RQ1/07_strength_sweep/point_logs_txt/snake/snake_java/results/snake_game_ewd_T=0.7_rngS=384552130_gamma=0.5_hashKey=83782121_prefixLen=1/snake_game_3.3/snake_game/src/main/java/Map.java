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
    private static final int DEFAULT_BOARD_WIDTH = 600;
    private static final int DEFAULT_BOARD_HEIGHT = 600;
    private static final int DEFAULT_UNIT_SIZE = 25;
    
    private final int boardWidth;
    private final int boardHeight;
    private final int unitSize;
    
    /**
     * Constructs a new Map instance with specified dimensions.
     *
     * @param boardWidth the width of the game board
     * @param boardHeight the height of the game board
     * @param unitSize the size of each unit on the game board
     */
    public Map(int boardWidth, int boardHeight, int unitSize) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.unitSize = unitSize;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        Point head = snake.getHead();
        
        // Check if head is outside the board boundaries
        if (head.x < 0 || head.x >= boardWidth / unitSize || 
            head.y < 0 || head.y >= boardHeight / unitSize) {
            return true;
        }
        
        // Check if snake collides with itself
        List<Point> body = snake.getBody();
        // Start from index 1 to skip the head
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}