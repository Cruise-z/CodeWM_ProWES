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
   * Constructor for Snake class.
   * Initializes snake with default values.
   */
  public Snake() {
    this.x = new int[MAX_LENGTH];
    this.y = new int[MAX_LENGTH];
    this.length = 3;
    this.direction = Direction.RIGHT;
    
    // Initialize snake position (for demonstration purposes)
    for (int i = 0; i < length; i++) {
      x[i] = 50 - i * 25;
      y[i] = 50;
    }
  }

  /**
   * Move the snake based on its current direction.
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
   * Grow the snake by adding one segment to the end.
   */
  public void grow() {
    if (length < MAX_LENGTH) {
      length++;
    }
  }

  /**
   * Reset the snake to initial state.
   */
  public void reset() {
    this.length = 3;
    this.direction = Direction.RIGHT;
    
    // Reset positions
    for (int i = 0; i < length; i++) {
      x[i] = 50 - i * 25;
      y[i] = 50;
    }
  }

  /**
   * Get the x coordinates of all snake segments.
   *
   * @return array of x coordinates
   */
  public int[] getX() {
    return x;
  }

  /**
   * Get the y coordinates of all snake segments.
   *
   * @return array of y coordinates
   */
  public int[] getY() {
    return y;
  }

  /**
   * Get the current length of the snake.
   *
   * @return snake length
   */
  public int getLength() {
    return length;
  }

  /**
   * Set the direction of the snake.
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
}