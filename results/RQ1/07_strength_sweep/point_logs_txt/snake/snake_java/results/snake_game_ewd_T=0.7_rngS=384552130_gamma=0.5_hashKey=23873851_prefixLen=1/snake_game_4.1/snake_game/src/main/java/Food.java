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
 * Food entity representing the food items that the snake can consume in the game.
 */
public class Food {
    private int x;
    private int y;

    /**
     * Default constructor for Food.
     */
    public Food() {
        // Initialize to invalid coordinates
        this.x = -1;
        this.y = -1;
    }

    /**
     * Generates a new food item at a random location that doesn't overlap with the snake.
     *
     * @param snake the snake instance to avoid overlapping with
     */
    public void generate(Snake snake) {
        // In a real implementation, this would generate a random position
        // that doesn't overlap with the snake's body.
        // For now, we'll set a fixed position for simplicity in this basic implementation.
        // In a full implementation, this would use a proper random generator
        // and collision checking with the snake.
        this.x = 300;
        this.y = 300;
    }

    /**
     * Consumes the food, which typically means removing it from the game.
     * In this simple implementation, we just reset its position.
     */
    public void consume() {
        // In a more complete implementation, this might trigger visual effects
        // or audio cues. For now, we simply mark the food as consumed
        // by setting its position to an invalid coordinate.
        this.x = -1;
        this.y = -1;
    }

    /**
     * Gets the X coordinate of the food.
     *
     * @return the X coordinate of the food
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the food.
     *
     * @return the Y coordinate of the food
     */
    public int getY() {
        return y;
    }
}