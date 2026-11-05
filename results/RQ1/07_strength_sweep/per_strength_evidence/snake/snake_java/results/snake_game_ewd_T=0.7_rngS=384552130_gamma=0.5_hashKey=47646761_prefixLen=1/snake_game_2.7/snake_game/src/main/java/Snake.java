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
  private static final int UNIT_SIZE = 25;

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
    // Initialize snake body at the center of the board
    int startX = 12 * UNIT_SIZE;  // Starting x position (center)
    int startY = 12 * UNIT_SIZE;  // Starting y position (center)
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }

  /**
   * Move the snake in its current direction.
   */
  public void move() {
    Point head = body.get(0);
    Point newHead = new Point(head);

    switch (direction) {
      case UP:
        newHead.translate(0, -UNIT_SIZE);
        break;
      case DOWN:
        newHead.translate(0, UNIT_SIZE);
        break;
      case LEFT:
        newHead.translate(-UNIT_SIZE, 0);
        break;
      case RIGHT:
        newHead.translate(UNIT_SIZE, 0);
        break;
    }

    body.add(0, newHead);
    body.remove(body.size() - 1);
  }

  /**
   * Grow the snake by adding a new segment at the tail.
   */
  public void grow() {
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
  }

  /**
   * Get the head of the snake.
   *
   * @return The head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Set the direction of the snake.
   *
   * @param direction The new direction
   */
  public void setDirection(Game.Direction direction) {
    // Prevent 180-degree turns
    if ((this.direction == Game.Direction.UP && direction != Game.Direction.DOWN) ||
        (this.direction == Game.Direction.DOWN && direction != Game.Direction.UP) ||
        (this.direction == Game.Direction.LEFT && direction != Game.Direction.RIGHT) ||
        (this.direction == Game.Direction.RIGHT && direction != Game.Direction.LEFT)) {
      this.direction = direction;
    }
  }

  /**
   * Get the body segments of the snake.
   *
   * @return List of points representing the snake body
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }
}