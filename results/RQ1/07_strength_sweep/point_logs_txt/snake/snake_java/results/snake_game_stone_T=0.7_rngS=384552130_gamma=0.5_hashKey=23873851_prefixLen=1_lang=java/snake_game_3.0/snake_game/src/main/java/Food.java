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
 * Food entity representing the food items that the snake can consume.
 */
public class Food {
    private int x;
    private int y;

    /**
     * Default constructor for Food.
     */
    public Food() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates food at a random position that doesn't overlap with the snake.
     *
     * @param snake the snake object to avoid overlapping with
     * @param map the game map for boundary checking
     */
    public void generate(Snake snake, Map map) {
        // This is a simplified implementation that just sets a random position
        // In a full implementation, we would ensure it doesn't overlap with snake
        // or go outside the map boundaries
        this.x = (int) (Math.random() * 24) * 25;
        this.y = (int) (Math.random() * 24) * 25;
    }

    /**
     * Checks if the snake has consumed the food.
     *
     * @param snake the snake object to check against
     * @return true if the snake has consumed the food, false otherwise
     */
    public boolean consume(Snake snake) {
        // Check if snake head is at the same position as food
        if (snake.getX(0) == x && snake.getY(0) == y) {
            return true;
        }
        return false;
    }

    /**
     * Gets the X coordinate of the food.
     *
     * @return the X coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the food.
     *
     * @return the Y coordinate
     */
    public int getY() {
        return y;
    }
}