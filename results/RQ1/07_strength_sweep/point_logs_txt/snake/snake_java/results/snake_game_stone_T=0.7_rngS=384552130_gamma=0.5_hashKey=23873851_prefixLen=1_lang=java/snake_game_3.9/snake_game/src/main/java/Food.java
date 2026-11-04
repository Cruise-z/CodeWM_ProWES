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
        // Generate random position
        x = (int) (Math.random() * map.getWidth()) / 25 * 25;
        y = (int) (Math.random() * map.getHeight()) / 25 * 25;
        
        // Make sure food doesn't appear on snake
        for (int i = 0; i < snake.getLength(); i++) {
            if (x == snake.getX(i) && y == snake.getY(i)) {
                generate(snake, map); // Try again if overlapping
                return;
            }
        }
    }

    /**
     * Checks if the snake has consumed the food.
     *
     * @param snake the snake object to check against
     * @return true if the snake head is at the same position as the food, false otherwise
     */
    public boolean consume(Snake snake) {
        return (snake.getX(0) == x && snake.getY(0) == y);
    }

    /**
     * Gets the x-coordinate of the food.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the food.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}