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
 * Snake entity representing the player-controlled snake in the game.
 */
public class Snake {
    private static final int MAX_LENGTH = 100;
    private int[] x;
    private int[] y;
    private int bodyLength;
    private char direction;

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        x = new int[MAX_LENGTH];
        y = new int[MAX_LENGTH];
        bodyLength = 3;
        direction = 'R'; // Start moving right
        reset();
    }

    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        // Initialize snake at the center of the board
        int centerX = 300;
        int centerY = 300;
        
        // Set initial positions (head and body segments)
        for (int i = 0; i < bodyLength; i++) {
            x[i] = centerX - i * 25; // 25 is UNIT_SIZE
            y[i] = centerY;
        }
    }

    /**
     * Moves the snake in the current direction.
     */
    public void move() {
        // Shift all body segments to the next position
        for (int i = bodyLength; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        // Move head based on direction
        switch (direction) {
            case 'U':
                y[0] -= 25; // UNIT_SIZE
                break;
            case 'D':
                y[0] += 25; // UNIT_SIZE
                break;
            case 'L':
                x[0] -= 25; // UNIT_SIZE
                break;
            case 'R':
                x[0] += 25; // UNIT_SIZE
                break;
        }
    }

    /**
     * Increases the length of the snake by one segment.
     */
    public void grow() {
        if (bodyLength < MAX_LENGTH) {
            bodyLength++;
        }
    }

    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction ('U', 'D', 'L', 'R')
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
     * Gets the X coordinate of the snake's head.
     *
     * @return the X coordinate of the head
     */
    public int getHeadX() {
        return x[0];
    }

    /**
     * Gets the Y coordinate of the snake's head.
     *
     * @return the Y coordinate of the head
     */
    public int getHeadY() {
        return y[0];
    }

    /**
     * Gets the X coordinate of a body segment.
     *
     * @param index the index of the body segment
     * @return the X coordinate of the specified body segment
     */
    public int getBodyX(int index) {
        return x[index];
    }

    /**
     * Gets the Y coordinate of a body segment.
     *
     * @param index the index of the body segment
     * @return the Y coordinate of the specified body segment
     */
    public int getBodyY(int index) {
        return y[index];
    }

    /**
     * Gets the current length of the snake.
     *
     * @return the current length of the snake
     */
    public int getBodyLength() {
        return bodyLength;
    }
}