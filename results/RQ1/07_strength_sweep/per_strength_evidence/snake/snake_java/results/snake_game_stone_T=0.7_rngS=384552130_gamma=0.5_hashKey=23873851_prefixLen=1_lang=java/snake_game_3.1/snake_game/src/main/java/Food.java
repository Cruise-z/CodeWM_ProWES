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
    private static final int UNIT_SIZE = 25;

    /**
     * Constructor initializes the food at a random position.
     */
    public Food() {
        // Initialize to default position
        x = 0;
        y = 0;
    }

    /**
     * Generates a new food item at a random position that doesn't overlap with the snake.
     *
     * @param snake the snake object to avoid overlapping with
     * @param map the game map to ensure food is within bounds
     */
    public void generate(Snake snake, Map map) {
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates
            x = (int) (Math.random() * (map.getWidth() / UNIT_SIZE)) * UNIT_SIZE;
            y = (int) (Math.random() * (map.getHeight() / UNIT_SIZE)) * UNIT_SIZE;
            
            // Check if the position overlaps with snake
            validPosition = true;
            for (int i = 0; i < snake.getLength(); i++) {
                if (x == snake.getX(i) && y == snake.getY(i)) {
                    validPosition = false;
                    break;
                }
            }
        }
    }

    /**
     * Checks if the snake has consumed the food and updates the game state accordingly.
     *
     * @param snake the snake object to check collision with
     * @return true if the snake has consumed the food, false otherwise
     */
    public boolean consume(Snake snake) {
        if (snake.getX(0) == x && snake.getY(0) == y) {
            return true;
        }
        return false;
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