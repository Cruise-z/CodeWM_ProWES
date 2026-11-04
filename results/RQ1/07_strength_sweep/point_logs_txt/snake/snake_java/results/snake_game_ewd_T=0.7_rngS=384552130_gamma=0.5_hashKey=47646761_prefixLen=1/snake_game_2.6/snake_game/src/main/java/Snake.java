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
  /**
   * Direction enum for snake movement.
   */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final Point INITIAL_POSITION = new Point(0, 0);
  private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

  private final List<Point> body;
  private Direction direction;
  private Point head;

  /**
   * Constructor initializes the snake with default values.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = INITIAL_DIRECTION;
    this.head = INITIAL_POSITION;
    reset();
  }

  /**
   * Reset the snake to initial state.
   */
  public void reset() {
    body.clear();
    
    // Initialize snake body with initial position and length
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(INITIAL_POSITION.x - i * 25, INITIAL_POSITION.y));
    }
    
    head = body.get(0);
  }

  /**
   * Move the snake based on its current direction.
   */
  public void move() {
    Point newHead = new Point(head);
    
    switch (direction) {
      case UP:
        newHead.translate(0, -25);
        break;
      case DOWN:
        newHead.translate(0, 25);
        break;
      case LEFT:
        newHead.translate(-25, 0);
        break;
      case RIGHT:
        newHead.translate(25, 0);
        break;
    }
    
    // Add new head position to body
    body.add(0, newHead);
    
    // Remove tail
    body.remove(body.size() - 1);
    
    // Update head reference
    head = body.get(0);
  }

  /**
   * Grow the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Add new segment at the end of the body
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
  }

  /**
   * Get the current head position of the snake.
   *
   * @return Head position as Point
   */
  public Point getHead() {
    return head;
  }

  /**
   * Get the body segments of the snake.
   *
   * @return List of body segments as Points
   */
  public List<Point> getBody() {
    return body;
  }

  /**
   * Set the direction of the snake.
   *
   * @param direction New direction for the snake
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
  }
}