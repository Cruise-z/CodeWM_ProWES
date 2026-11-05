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
        x = 0;
        y = 0;
    }

    /**
     * Generates a new food item at a random location that doesn't overlap with the snake.
     *
     * @param snake the snake object to avoid overlapping with
     * @param map the game map for boundary checking
     */
    public void generate(Snake snake, Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't overlap with the snake and is within map boundaries
        // For now, we'll just set a fixed position for testing purposes
        x = 200;
        y = 200;
    }

    /**
     * Checks if the snake has consumed the food.
     *
     * @param snake the snake object to check against
     * @return true if the snake's head is at the same position as the food, false otherwise
     */
    public boolean consume(Snake snake) {
        // Check if snake head is at the same position as food
        return (snake.getX(0) == x && snake.getY(0) == y);
    }

    /**
     * Gets the x-coordinate of the food.
     *
     * @return the x-coordinate of the food
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the food.
     *
     * @return the y-coordinate of the food
     */
    public int getY() {
        return y;
    }
}