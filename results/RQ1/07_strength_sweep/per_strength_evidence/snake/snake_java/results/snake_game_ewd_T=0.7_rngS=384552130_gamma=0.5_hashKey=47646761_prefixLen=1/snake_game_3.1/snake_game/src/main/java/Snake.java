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
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private final List<Point> body;
  private Game.Direction direction;

  /**
   * Constructor initializes the snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Game.Direction.RIGHT;
    reset();
  }

  /**
   * Reset the snake to its initial state.
   */
  public void reset() {
    body.clear();
    // Initialize snake body with default position
    int startX = 5;
    int startY = 5;
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i, startY));
    }
    direction = Game.Direction.RIGHT;
  }

  /**
   * Move the snake in its current direction.
   */
  public void move() {
    Point head = getHead();
    Point newHead = new Point(head);

    switch (direction) {
      case UP:
        newHead.translate(0, -1);
        break;
      case DOWN:
        newHead.translate(0, 1);
        break;
      case LEFT:
        newHead.translate(-1, 0);
        break;
      case RIGHT:
        newHead.translate(1, 0);
        break;
    }

    body.remove(body.size() - 1); // Remove tail
    body.add(0, newHead); // Add new head
  }

  /**
   * Grow the snake by adding a new segment at the tail.
   */
  public void grow() {
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
  }

  /**
   * Get the current head position of the snake.
   *
   * @return The head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Set the direction of the snake.
   *
   * @param direction The new direction to set
   */
  public void setDirection(Game.Direction direction) {
    this.direction = direction;
  }

  /**
   * Get the current body segments of the snake.
   *
   * @return A list of points representing the snake's body
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }
}