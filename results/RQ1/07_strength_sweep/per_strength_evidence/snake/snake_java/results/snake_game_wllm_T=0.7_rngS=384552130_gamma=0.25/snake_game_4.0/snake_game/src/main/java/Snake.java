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
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and direction management.
 */
public class Snake {
    private static final int MAX_LENGTH = 100;
    private int[] x;
    private int[] y;
    private int length;
    private char direction;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default position and length.
     */
    public Snake() {
        x = new int[MAX_LENGTH];
        y = new int[MAX_LENGTH];
        length = 3;
        direction = 'R'; // Start moving right
        
        // Initialize snake body positions
        // Head at center of board
        x[0] = 300;
        y[0] = 300;
        
        // Body segments
        for (int i = 1; i < length; i++) {
            x[i] = x[0] - i * 25;
            y[i] = y[0];
        }
    }

    /**
     * Moves the snake in the current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Move body segments
        for (int i = length; i > 0; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }

        // Move head based on direction
        switch (direction) {
            case 'U':
                y[0] -= 25;
                break;
            case 'D':
                y[0] += 25;
                break;
            case 'L':
                x[0] -= 25;
                break;
            case 'R':
                x[0] += 25;
                break;
        }
    }

    /**
     * Increases the length of the snake by one segment.
     * Adds a new segment at the tail position.
     */
    public void grow() {
        if (length < MAX_LENGTH) {
            length++;
        }
    }

    /**
     * Sets the direction of the snake.
     * 
     * @param direction The new direction ('U', 'D', 'L', 'R')
     */
    public void setDirection(char direction) {
        // Prevent 180-degree turns
        if ((this.direction == 'U' && direction != 'D') ||
            (this.direction == 'D' && direction != 'U') ||
            (this.direction == 'L' && direction != 'R') ||
            (this.direction == 'R' && direction != 'L')) {
            this.direction = direction;
        }
    }

    /**
     * Gets the x-coordinates of all snake segments.
     * 
     * @return Array containing x-coordinates of all segments
     */
    public int[] getX() {
        return x;
    }

    /**
     * Gets the y-coordinates of all snake segments.
     * 
     * @return Array containing y-coordinates of all segments
     */
    public int[] getY() {
        return y;
    }

    /**
     * Gets the current length of the snake.
     * 
     * @return The current length of the snake
     */
    public int getLength() {
        return length;
    }
}