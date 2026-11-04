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
 * Snake entity representing the player's snake in the game.
 */
public class Snake {
    /**
     * Direction enum for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private static final int MAX_LENGTH = 100;
    private final int[] x = new int[MAX_LENGTH];
    private final int[] y = new int[MAX_LENGTH];
    private int length;
    private Direction direction;

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        reset();
    }

    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        // Initialize snake at center of board
        int centerX = 300;
        int centerY = 300;
        
        // Initial snake length
        length = 3;
        
        // Place snake segments
        for (int i = 0; i < length; i++) {
            x[i] = centerX - i * 25;
            y[i] = centerY;
        }
        
        // Initial direction
        direction = Direction.RIGHT;
    }

    /**
     * Moves the snake in its current direction.
     */
    public void move() {
        // Shift all segments forward
        for (int i = length - 1; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        // Move head based on direction
        switch (direction) {
            case UP:
                y[0] -= 25;
                break;
            case DOWN:
                y[0] += 25;
                break;
            case LEFT:
                x[0] -= 25;
                break;
            case RIGHT:
                x[0] += 25;
                break;
        }
    }

    /**
     * Increases the snake length by one segment.
     */
    public void grow() {
        if (length < MAX_LENGTH) {
            length++;
        }
    }

    /**
     * Gets the X coordinate of a segment.
     *
     * @param index the index of the segment
     * @return the X coordinate
     */
    public int getX(int index) {
        return x[index];
    }

    /**
     * Gets the Y coordinate of a segment.
     *
     * @param index the index of the segment
     * @return the Y coordinate
     */
    public int getY(int index) {
        return y[index];
    }

    /**
     * Gets the current length of the snake.
     *
     * @return the length
     */
    public int getLength() {
        return length;
    }

    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the direction
     */
    public Direction getDirection() {
        return direction;
    }
}