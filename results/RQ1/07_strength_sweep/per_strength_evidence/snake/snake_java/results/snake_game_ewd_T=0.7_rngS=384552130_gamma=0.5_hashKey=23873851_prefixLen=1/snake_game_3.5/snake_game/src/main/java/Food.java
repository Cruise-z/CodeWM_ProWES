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
 * Food entity representing the food that the snake can eat in the game.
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
     * Generates food at a random location that is not occupied by the snake.
     *
     * @param snake the snake object to avoid when generating food
     */
    public void generate(Snake snake) {
        // In a real implementation, this would generate a random position
        // that is not occupied by the snake. For now, we'll use a fixed position
        // to ensure basic functionality.
        this.x = 200;
        this.y = 200;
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

    /**
     * Consumes the food (typically called when the snake eats it).
     */
    public void consume() {
        // In a more complete implementation, this might reset the food position
        // or trigger generation of new food. For now, we just mark it as consumed
        // by setting invalid coordinates.
        this.x = -1;
        this.y = -1;
    }
}