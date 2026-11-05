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
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides information about the snake's position.
 */
public class Snake {
  private static final int MAX_LENGTH = 100;
  private int length;
  private char direction;
  private final int[] x;
  private final int[] y;

  /**
   * Constructor for the Snake class.
   * Initializes the snake with a default length of 3 and sets initial position.
   */
  public Snake() {
    length = 3;
    direction = 'R'; // Start moving right
    x = new int[MAX_LENGTH];
    y = new int[MAX_LENGTH];
    
    // Initialize snake body at the center of the board
    int startX = 300;
    int startY = 300;
    for (int i = 0; i < length; i++) {
      x[i] = startX - i * 25; // Each segment is 25 pixels apart
      y[i] = startY;
    }
  }

  /**
   * Moves the snake one unit in the current direction.
   * Updates the positions of all segments based on the current direction.
   */
  public void move() {
    // Shift all body segments forward
    for (int i = length - 1; i > 0; i--) {
      x[i] = x[i - 1];
      y[i] = y[i - 1];
    }

    // Move head based on direction
    switch (direction) {
      case 'U':
        y[0] -= 25; // Move up
        break;
      case 'D':
        y[0] += 25; // Move down
        break;
      case 'L':
        x[0] -= 25; // Move left
        break;
      case 'R':
        x[0] += 25; // Move right
        break;
    }
  }

  /**
   * Increases the length of the snake by one segment.
   * Adds a new segment at the tail of the snake.
   */
  public void grow() {
    if (length < MAX_LENGTH) {
      length++;
    }
  }

  /**
   * Resets the snake to its initial state.
   * Clears the snake and reinitializes it at the center of the board.
   */
  public void reset() {
    length = 3;
    direction = 'R';
    int startX = 300;
    int startY = 300;
    for (int i = 0; i < length; i++) {
      x[i] = startX - i * 25;
      y[i] = startY;
    }
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction The new direction ('U', 'D', 'L', 'R')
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
   * Gets the x-coordinate of the snake's head.
   *
   * @return The x-coordinate of the head
   */
  public int getHeadX() {
    return x[0];
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return The y-coordinate of the head
   */
  public int getHeadY() {
    return y[0];
  }

  /**
   * Gets the x-coordinate of a specific segment.
   *
   * @param index The index of the segment
   * @return The x-coordinate of the specified segment
   */
  public int getX(int index) {
    return x[index];
  }

  /**
   * Gets the y-coordinate of a specific segment.
   *
   * @param index The index of the segment
   * @return The y-coordinate of the specified segment
   */
  public int getY(int index) {
    return y[index];
  }

  /**
   * Gets the current length of the snake.
   *
   * @return The current length of the snake
   */
  public int getLength() {
    return length;
  }
}