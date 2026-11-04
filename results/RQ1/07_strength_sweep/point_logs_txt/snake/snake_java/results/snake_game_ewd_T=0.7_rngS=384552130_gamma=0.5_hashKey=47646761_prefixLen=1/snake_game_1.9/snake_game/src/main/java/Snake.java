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
 * Snake represents the snake entity in the game, handling its movement and growth.
 */
public class Snake {
  /** Enum representing the possible directions the snake can move. */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final int MAX_LENGTH = 100;

  private final int[] x;
  private final int[] y;
  private int length;
  private Direction direction;

  /**
   * Constructor for the Snake class.
   * Initializes the snake with a default length and position.
   */
  public Snake() {
    this.x = new int[MAX_LENGTH];
    this.y = new int[MAX_LENGTH];
    this.length = INITIAL_LENGTH;
    this.direction = Direction.RIGHT;

    // Initialize snake body at the center of the board
    int startX = 300;
    int startY = 300;
    for (int i = 0; i < length; i++) {
      x[i] = startX - i * 25;
      y[i] = startY;
    }
  }

  /**
   * Moves the snake one unit in its current direction.
   */
  public void move() {
    // Shift all body parts one position forward
    for (int i = length - 1; i > 0; i--) {
      x[i] = x[i - 1];
      y[i] = y[i - 1];
    }

    // Move the head based on direction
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
   * Increases the length of the snake by one unit.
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
   * Gets the x-coordinate of a specific body part.
   *
   * @param index index of the body part
   * @return x-coordinate of the specified body part
   */
  public int getX(int index) {
    return x[index];
  }

  /**
   * Gets the y-coordinate of a specific body part.
   *
   * @param index index of the body part
   * @return y-coordinate of the specified body part
   */
  public int getY(int index) {
    return y[index];
  }

  /**
   * Gets the current length of the snake.
   *
   * @return length of the snake
   */
  public int getLength() {
    return length;
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction new direction for the snake
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
  }
}