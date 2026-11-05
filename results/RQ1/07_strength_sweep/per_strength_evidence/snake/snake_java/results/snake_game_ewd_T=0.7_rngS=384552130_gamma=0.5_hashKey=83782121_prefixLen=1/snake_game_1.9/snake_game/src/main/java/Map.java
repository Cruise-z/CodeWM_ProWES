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
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or the snake's own body.
 */
public class Map {
    private static final int UNIT_SIZE = 25;
    private final int width;
    private final int height;

    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  The width of the game map
     * @param height The height of the game map
     * @param unitSize The size of each unit in the grid
     */
    public Map(int width, int height, int unitSize) {
        this.width = width;
        this.height = height;
        // Note: UNIT_SIZE is kept for consistency with existing code structure
        // but not directly used here since we're given unitSize parameter
    }

    /**
     * Checks for collisions between the snake head and the map boundaries
     * or the snake's own body.
     *
     * @param head The head position of the snake
     * @param body The body segments of the snake
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Point head, List<Point> body) {
        // Check collision with map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }

        // Check collision with snake body (excluding the head)
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }

        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}