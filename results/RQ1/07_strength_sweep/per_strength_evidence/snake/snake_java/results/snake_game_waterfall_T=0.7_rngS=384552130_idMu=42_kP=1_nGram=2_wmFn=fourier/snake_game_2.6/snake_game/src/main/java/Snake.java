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
  private int[] bodyX;
  private int[] bodyY;
  private int length;
  private Direction direction;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    bodyX = new int[MAX_LENGTH];
    bodyY = new int[MAX_LENGTH];
    length = 3;
    direction = Direction.RIGHT;
    
    // Initialize snake body at center of the board
    int startX = 12;
    int startY = 12;
    for (int i = 0; i < length; i++) {
      bodyX[i] = startX - i;
      bodyY[i] = startY;
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Shift body segments
    for (int i = length - 1; i > 0; i--) {
      bodyX[i] = bodyX[i - 1];
      bodyY[i] = bodyY[i - 1];
    }
    
    // Move head based on direction
    switch (direction) {
      case UP:
        bodyY[0]--;
        break;
      case DOWN:
        bodyY[0]++;
        break;
      case LEFT:
        bodyX[0]--;
        break;
      case RIGHT:
        bodyX[0]++;
        break;
    }
  }

  /**
   * Increases the snake's length by one segment.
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
    return bodyX[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of the head
   */
  public int getHeadY() {
    return bodyY[0];
  }

  /**
   * Gets the x-coordinate of a body segment.
   *
   * @param index the index of the body segment
   * @return x-coordinate of the specified body segment
   */
  public int getBodyX(int index) {
    return bodyX[index];
  }

  /**
   * Gets the y-coordinate of a body segment.
   *
   * @param index the index of the body segment
   * @return y-coordinate of the specified body segment
   */
  public int getBodyY(int index) {
    return bodyY[index];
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
    UP, DOWN, LEFT, RIGHT
  }
}