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

    private static final int INITIAL_LENGTH = 3;
    private static final int MAX_LENGTH = 100;

    private int[] x;
    private int[] y;
    private int length;
    private Direction direction;
    private Direction nextDirection;

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        x = new int[MAX_LENGTH];
        y = new int[MAX_LENGTH];
        length = INITIAL_LENGTH;
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        
        // Initialize snake position (for demonstration purposes)
        for (int i = 0; i < length; i++) {
            x[i] = 50 - i * 25;
            y[i] = 50;
        }
    }

    /**
     * Moves the snake based on its current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Shift body positions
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
     * Increases the snake's length when it consumes food.
     */
    public void grow() {
        if (length < MAX_LENGTH) {
            length++;
        }
    }

    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        length = INITIAL_LENGTH;
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        
        // Reset positions
        for (int i = 0; i < length; i++) {
            x[i] = 50 - i * 25;
            y[i] = 50;
        }
    }

    /**
     * Sets the next direction for the snake.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction != Direction.UP && direction == Direction.DOWN) ||
            (this.direction != Direction.DOWN && direction == Direction.UP) ||
            (this.direction != Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction != Direction.RIGHT && direction == Direction.LEFT)) {
            nextDirection = direction;
        }
    }

    /**
     * Gets the x-coordinate of a segment of the snake.
     *
     * @param index the index of the segment
     * @return the x-coordinate of the segment
     */
    public int getX(int index) {
        return x[index];
    }

    /**
     * Gets the y-coordinate of a segment of the snake.
     *
     * @param index the index of the segment
     * @return the y-coordinate of the segment
     */
    public int getY(int index) {
        return y[index];
    }

    /**
     * Gets the current length of the snake.
     *
     * @return the length of the snake
     */
    public int getLength() {
        return length;
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
}