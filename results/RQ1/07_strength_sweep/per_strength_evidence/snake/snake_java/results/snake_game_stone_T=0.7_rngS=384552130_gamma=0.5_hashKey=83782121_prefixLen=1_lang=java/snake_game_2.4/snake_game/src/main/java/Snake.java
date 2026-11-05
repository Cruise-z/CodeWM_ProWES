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
import java.util.ArrayList;
import java.util.List;

/**
 * Snake represents the snake entity in the game.
 * It handles the snake's movement, growth, and direction.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private static final char INITIAL_DIRECTION = 'R'; // Right
  private static final int INITIAL_X = 75;
  private static final int INITIAL_Y = 75;

  private final List<Point> body;
  private char direction;
  private boolean growing;

  /**
   * Constructor initializes the snake with default values.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = INITIAL_DIRECTION;
    this.growing = false;
    reset();
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    direction = INITIAL_DIRECTION;
    
    // Initialize snake body with default positions
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(INITIAL_X - i * 25, INITIAL_Y));
    }
  }

  /**
   * Moves the snake in the current direction.
   */
  public void move() {
    if (!growing) {
      // Remove tail if not growing
      body.remove(body.size() - 1);
    } else {
      // Reset growing flag after growing
      growing = false;
    }

    // Get current head position
    Point head = body.get(0);
    Point newHead = new Point(head.x, head.y);

    // Update head position based on direction
    switch (direction) {
      case 'U': // Up
        newHead.y -= 25;
        break;
      case 'D': // Down
        newHead.y += 25;
        break;
      case 'L': // Left
        newHead.x -= 25;
        break;
      case 'R': // Right
        newHead.x += 25;
        break;
    }

    // Add new head position
    body.add(0, newHead);
  }

  /**
   * Makes the snake grow by adding a new segment to its body.
   */
  public void grow() {
    growing = true;
  }

  /**
   * Gets the current direction of the snake.
   *
   * @return the direction character ('U', 'D', 'L', 'R')
   */
  public char getDirection() {
    return direction;
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction the new direction character ('U', 'D', 'L', 'R')
   */
  public void setDirection(char direction) {
    this.direction = direction;
  }

  /**
   * Gets the head of the snake.
   *
   * @return the head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Gets the x coordinate of the snake's head.
   *
   * @return the x coordinate of the head
   */
  public int getHeadX() {
    return body.get(0).x;
  }

  /**
   * Gets the y coordinate of the snake's head.
   *
   * @return the y coordinate of the head
   */
  public int getHeadY() {
    return body.get(0).y;
  }

  /**
   * Gets the entire body of the snake.
   *
   * @return a list of Points representing the snake's body
   */
  public List<Point> getBody() {
    return body;
  }
}