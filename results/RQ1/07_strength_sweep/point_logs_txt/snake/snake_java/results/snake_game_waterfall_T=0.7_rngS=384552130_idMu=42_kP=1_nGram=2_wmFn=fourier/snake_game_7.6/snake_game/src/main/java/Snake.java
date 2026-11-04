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

import java.awt.*;
import java.util.Arrays;

/**
 * Snake class implements snake movement and growth mechanics.
 */
public class Snake {
  private static final int MAX_LENGTH = 100;
  private Point[] body;
  private int length;
  private int direction;

  /**
   * Constructor initializes the snake with default values.
   */
  public Snake() {
    this.body = new Point[MAX_LENGTH];
    this.length = 3;
    this.direction = KeyEvent.VK_RIGHT;
    
    // Initialize snake body at the center of the board
    int startX = 12 * 25; // Starting x position (middle of the board)
    int startY = 12 * 25; // Starting y position (middle of the board)
    
    for (int i = 0; i < length; i++) {
      body[i] = new Point(startX - i * 25, startY);
    }
  }

  /**
   * Moves the snake in the current direction.
   */
  public void move() {
    // Shift all body segments forward
    for (int i = length - 1; i > 0; i--) {
      body[i] = new Point(body[i - 1]);
    }
    
    // Move the head according to direction
    Point head = body[0];
    switch (direction) {
      case KeyEvent.VK_UP:
        body[0] = new Point(head.x, head.y - 25);
        break;
      case KeyEvent.VK_DOWN:
        body[0] = new Point(head.x, head.y + 25);
        break;
      case KeyEvent.VK_LEFT:
        body[0] = new Point(head.x - 25, head.y);
        break;
      case KeyEvent.VK_RIGHT:
        body[0] = new Point(head.x + 25, head.y);
        break;
    }
  }

  /**
   * Increases the snake's length by one segment.
   */
  public void grow() {
    if (length < MAX_LENGTH) {
      // Add a new segment at the tail
      body[length] = new Point(body[length - 1]);
      length++;
    }
  }

  /**
   * Gets the current head position of the snake.
   *
   * @return Point representing the head position
   */
  public Point getHead() {
    return body[0];
  }

  /**
   * Gets the current body segments of the snake.
   *
   * @return Array of Points representing body segments
   */
  public Point[] getBody() {
    return Arrays.copyOf(body, length);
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
   * Sets the direction of the snake movement.
   *
   * @param direction Key code representing direction
   */
  public void setDirection(int direction) {
    // Prevent 180-degree turns
    if ((this.direction == KeyEvent.VK_UP && direction != KeyEvent.VK_DOWN) ||
        (this.direction == KeyEvent.VK_DOWN && direction != KeyEvent.VK_UP) ||
        (this.direction == KeyEvent.VK_LEFT && direction != KeyEvent.VK_RIGHT) ||
        (this.direction == KeyEvent.VK_RIGHT && direction != KeyEvent.VK_LEFT)) {
      this.direction = direction;
    }
  }
}