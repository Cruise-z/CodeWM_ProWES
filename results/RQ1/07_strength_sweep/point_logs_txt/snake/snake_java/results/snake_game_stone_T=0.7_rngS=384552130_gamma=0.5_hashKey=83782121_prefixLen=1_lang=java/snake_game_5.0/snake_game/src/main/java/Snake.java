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
  private static final int UNIT_SIZE = 25;

  /**
   * Constructor initializes the snake with default values.
   */
  public Snake() {
    body = new ArrayList<>();
    reset();
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    // Initialize snake at the center of the board
    int startX = 300; // Assuming board width is 600
    int startY = 300; // Assuming board height is 600
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
    direction = Direction.RIGHT;
  }

  /**
   * Moves the snake in the current direction.
   */
  public void move() {
    Point head = getHead();
    Point newHead = new Point(head);

    switch (direction) {
      case UP:
        newHead.y -= UNIT_SIZE;
        break;
      case DOWN:
        newHead.y += UNIT_SIZE;
        break;
      case LEFT:
        newHead.x -= UNIT_SIZE;
        break;
      case RIGHT:
        newHead.x += UNIT_SIZE;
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
   * Gets the head position of the snake.
   *
   * @return the head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Gets the entire body of the snake.
   *
   * @return a list of Points representing the snake's body
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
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
}