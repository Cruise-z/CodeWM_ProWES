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
 * Snake entity that handles movement and growth logic.
 */
public class Snake {
    /** Enum representing the direction of the snake. */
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
     * Initializes a new Snake instance with default position and direction.
     */
    public Snake() {
        this.x = new int[MAX_LENGTH];
        this.y = new int[MAX_LENGTH];
        this.length = INITIAL_LENGTH;
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize snake body at the center of the board
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            x[i] = 300 - i * 25;
            y[i] = 300;
        }
    }

    /**
     * Moves the snake in its current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Shift body segments
        for (int i = length - 1; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        
        // Move head according to direction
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
     * Increases the length of the snake by one segment.
     */
    public void grow() {
        if (length < MAX_LENGTH) {
            length++;
        }
    }

    /**
     * Gets the x-coordinate of the snake's head.
     *
     * @return x-coordinate of the head
     */
    public int getHeadX() {
        return x[0];
    }

    /**
     * Gets the y-coordinate of the snake's head.
     *
     * @return y-coordinate of the head
     */
    public int getHeadY() {
        return y[0];
    }

    /**
     * Sets the next direction for the snake.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction != Direction.UP && direction == Direction.DOWN) ||
            (this.direction != Direction.DOWN && direction == Direction.UP) ||
            (this.direction != Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction != Direction.RIGHT && direction == Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }
}