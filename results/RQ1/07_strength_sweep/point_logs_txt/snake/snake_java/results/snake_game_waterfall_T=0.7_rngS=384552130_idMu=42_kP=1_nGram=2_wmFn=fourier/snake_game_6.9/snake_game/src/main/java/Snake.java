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
 * Snake entity that manages movement and growth.
 */
public class Snake {
  private static final int MAX_LENGTH = 100;
  private int[] x;
  private int[] y;
  private int length;
  private char direction;

  /**
   * Initializes the snake with default position and length.
   */
  public Snake() {
    x = new int[MAX_LENGTH];
    y = new int[MAX_LENGTH];
    length = 3;
    direction = 'R'; // Start moving right
    
    // Initialize snake body at center of the board
    int centerX = 12;
    int centerY = 12;
    
    for (int i = 0; i < length; i++) {
      x[i] = centerX - i;
      y[i] = centerY;
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Shift body segments
    for (int i = length - 1; i > 0; i--) {
      x[i] = x[i - 1];
      y[i] = y[i - 1];
    }
    
    // Move head based on direction
    switch (direction) {
      case 'U':
        y[0]--;
        break;
      case 'D':
        y[0]++;
        break;
      case 'L':
        x[0]--;
        break;
      case 'R':
        x[0]++;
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
   * @return x-coordinate of head
   */
  public int getHeadX() {
    return x[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of head
   */
  public int getHeadY() {
    return y[0];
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
   * Gets the current length of the snake.
   *
   * @return length of the snake
   */
  public int getLength() {
    return length;
  }

  /**
   * Gets the x-coordinates of all snake segments.
   *
   * @return array of x-coordinates
   */
  public int[] getX() {
    return x;
  }

  /**
   * Gets the y-coordinates of all snake segments.
   *
   * @return array of y-coordinates
   */
  public int[] getY() {
    return y;
  }
}