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
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    private static final int UNIT_SIZE = 25;
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 600;
    private int x;
    private int y;

    /**
     * Constructor for the Food class.
     * Initializes food at a random position.
     */
    public Food() {
        generate();
    }

    /**
     * Generates a new random position for the food.
     */
    public void generate() {
        // Generate random x and y coordinates within the board boundaries
        x = (int) (Math.random() * (BOARD_WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        y = (int) (Math.random() * (BOARD_HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
    }

    /**
     * Consumes the food (currently does nothing, but can be extended for future functionality).
     */
    public void consume() {
        // Placeholder for potential future implementation
    }

    /**
     * Gets the x-coordinate of the food.
     * 
     * @return The x-coordinate of the food
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the food.
     * 
     * @return The y-coordinate of the food
     */
    public int getY() {
        return y;
    }
}