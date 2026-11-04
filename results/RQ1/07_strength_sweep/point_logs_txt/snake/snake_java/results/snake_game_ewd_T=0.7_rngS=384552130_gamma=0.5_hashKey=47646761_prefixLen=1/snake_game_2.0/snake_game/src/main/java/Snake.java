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
 * Snake represents the snake entity in the game.
 */
public class Snake {
  /** Enum representing the direction of the snake. */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int MAX_LENGTH = 100;
  private final int[] x;
  private final int[] y;
  private int length;
  private Direction direction;

  /**
   * Constructor for the Snake class.
   * Initializes the snake with default position and direction.
   */
  public Snake() {
    this.x = new int[MAX_LENGTH];
    this.y = new int[MAX_LENGTH];
    this.length = 3;
    this.direction = Direction.RIGHT;

    // Initialize snake body at the center of the board
    int centerX = 300;
    int centerY = 300;
    for (int i = 0; i < length; i++) {
      x[i] = centerX - i * 25;
      y[i] = centerY;
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Shift body segments
    for (int i = length; i > 0; i--) {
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
   * @return x-coordinate of the snake's head
   */
  public int getHeadX() {
    return x[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of the snake's head
   */
  public int getHeadY() {
    return y[0];
  }

  /**
   * Gets the x-coordinate of a specific segment of the snake.
   *
   * @param index Index of the segment
   * @return x-coordinate of the specified segment
   */
  public int getX(int index) {
    return x[index];
  }

  /**
   * Gets the y-coordinate of a specific segment of the snake.
   *
   * @param index Index of the segment
   * @return y-coordinate of the specified segment
   */
  public int getY(int index) {
    return y[index];
  }

  /**
   * Gets the current length of the snake.
   *
   * @return Length of the snake
   */
  public int getLength() {
    return length;
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction New direction for the snake
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
  }
}