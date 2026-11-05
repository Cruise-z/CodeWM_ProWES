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
 * Food entity that handles generation and consumption logic.
 */
public class Food {
    private int x;
    private int y;
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 600;
    private static final int UNIT_SIZE = 25;
    private static final int MAX_X = BOARD_WIDTH / UNIT_SIZE - 1;
    private static final int MAX_Y = BOARD_HEIGHT / UNIT_SIZE - 1;

    /**
     * Initializes a new Food instance.
     */
    public Food() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Generates food at a random location on the board.
     */
    public void generate() {
        // Generate random coordinates within the board boundaries
        this.x = (int) (Math.random() * MAX_X);
        this.y = (int) (Math.random() * MAX_Y);
    }

    /**
     * Gets the x-coordinate of the food.
     *
     * @return x-coordinate of the food
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the food.
     *
     * @return y-coordinate of the food
     */
    public int getY() {
        return y;
    }

    /**
     * Consumes the food (currently a placeholder method).
     */
    public void consume() {
        // In this simple implementation, consuming just means
        // that the food will be regenerated in a new location
        // when the snake eats it. This method exists for
        // consistency with the design pattern and future extensions.
    }
}