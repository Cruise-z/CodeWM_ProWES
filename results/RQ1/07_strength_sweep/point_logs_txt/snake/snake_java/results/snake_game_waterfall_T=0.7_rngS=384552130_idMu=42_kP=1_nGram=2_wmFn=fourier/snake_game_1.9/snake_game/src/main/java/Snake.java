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
  private char direction;

  /**
   * Initializes a new snake with default position and length.
   */
  public Snake() {
    x = new int[MAX_LENGTH];
    y = new int[MAX_LENGTH];
    length = 3;
    direction = 'R'; // Start moving right
    
    // Initialize snake body at center of the board
    int centerX = 12 * 25; // Assuming UNIT_SIZE = 25 and center X
    int centerY = 12 * 25; // Assuming UNIT_SIZE = 25 and center Y
    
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
  public int getXHead() {
    return x[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of head
   */
  public int getYHead() {
    return y[0];
  }

  /**
   * Gets the x-coordinate of a specific segment.
   *
   * @param index the segment index
   * @return x-coordinate of the segment
   */
  public int getX(int index) {
    return x[index];
  }

  /**
   * Gets the y-coordinate of a specific segment.
   *
   * @param index the segment index
   * @return y-coordinate of the segment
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
}