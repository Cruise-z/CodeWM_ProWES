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
 * It handles the snake's movement, growth, and current direction.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private final List<Point> body;
  private Direction direction;

  /**
   * Constructor initializes the snake with a default direction and body.
   */
  public Snake() {
    this.direction = Direction.RIGHT;
    this.body = new ArrayList<>();
    reset();
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    // Initialize snake at the center of the board
    int startX = 12 * 25; // Assuming UNIT_SIZE is 25
    int startY = 12 * 25;
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * 25, startY));
    }
  }

  /**
   * Moves the snake in the current direction.
   */
  public void move() {
    Point head = body.get(0);
    Point newHead = new Point(head);

    switch (direction) {
      case UP:
        newHead.y -= 25;
        break;
      case DOWN:
        newHead.y += 25;
        break;
      case LEFT:
        newHead.x -= 25;
        break;
      case RIGHT:
        newHead.x += 25;
        break;
    }

    body.add(0, newHead);
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
  }

  /**
   * Gets the current direction of the snake.
   *
   * @return the current direction
   */
  public Direction getDirection() {
    return direction;
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction the new direction
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
  }

  /**
   * Gets the body segments of the snake.
   *
   * @return the list of body points
   */
  public List<Point> getBody() {
    return body;
  }
}