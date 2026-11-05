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
 * Map entity representing the game map and handling collision detection.
 */
public class Map {
    private final int width;
    private final int height;
    private final int unitSize;

    /**
     * Constructor initializes the game map with specified dimensions.
     *
     * @param width the width of the game map
     * @param height the height of the game map
     * @param unitSize the size of each unit on the map
     */
    public Map(int width, int height, int unitSize) {
        this.width = width;
        this.height = height;
        this.unitSize = unitSize;
    }

    /**
     * Checks if the given coordinates are outside the boundaries of the map.
     *
     * @param x the X coordinate to check
     * @param y the Y coordinate to check
     * @return true if the coordinates are outside the map boundaries, false otherwise
     */
    public boolean checkCollision(int x, int y) {
        // Check if the coordinates are outside the left or right boundaries
        if (x < 0 || x >= width) {
            return true;
        }
        
        // Check if the coordinates are outside the top or bottom boundaries
        if (y < 0 || y >= height) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}