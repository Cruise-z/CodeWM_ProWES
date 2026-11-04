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
  private static final int MAX_LENGTH = 1000;
  private int[] x;
  private int[] y;
  private int length;
  private Direction direction;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    x = new int[MAX_LENGTH];
    y = new int[MAX_LENGTH];
    length = 3;
    direction = Direction.RIGHT;
    
    // Initialize snake body at the center of the board
    int startX = 12 * 25; // Starting x position (middle of the board)
    int startY = 12 * 25; // Starting y position (middle of the board)
    
    for (int i = 0; i < length; i++) {
      x[i] = startX - i * 25;
      y[i] = startY;
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Shift all body segments to the next position
    for (int i = length; i > 0; i--) {
      x[i] = x[i - 1];
      y[i] = y[i - 1];
    }
    
    // Move the head according to the current direction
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
  public int getX() {
    return x[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of the head
   */
  public int getY() {
    return y[0];
  }

  /**
   * Gets the x-coordinate of a specific segment of the snake.
   *
   * @param index the segment index
   * @return x-coordinate of the specified segment
   */
  public int getX(int index) {
    return x[index];
  }

  /**
   * Gets the y-coordinate of a specific segment of the snake.
   *
   * @param index the segment index
   * @return y-coordinate of the specified segment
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
   * Changes the direction of the snake.
   *
   * @param direction the new direction
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((this.direction != Direction.UP && this.direction != Direction.DOWN) ||
        (this.direction != Direction.LEFT && this.direction != Direction.RIGHT)) {
      this.direction = direction;
    }
  }

  /**
   * Enum representing the possible directions the snake can move.
   */
  public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  }
}