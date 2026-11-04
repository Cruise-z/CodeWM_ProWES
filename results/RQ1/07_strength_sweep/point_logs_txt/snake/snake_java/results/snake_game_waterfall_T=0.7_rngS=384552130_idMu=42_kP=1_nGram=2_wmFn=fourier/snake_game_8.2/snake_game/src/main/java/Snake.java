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
 * Snake class implements snake movement and growth logic.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  private List<Point> body;
  private Direction direction;
  private Direction nextDirection;

  /**
   * Constructor initializes the snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    
    // Initialize snake body at the center of the board
    int startX = 12 * UNIT_SIZE; // Start at x=300
    int startY = 12 * UNIT_SIZE; // Start at y=300
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Update direction
    direction = nextDirection;
    
    // Get the current head position
    Point head = body.get(0);
    Point newHead = new Point(head);
    
    // Calculate new head position based on direction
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
    
    // Add new head position
    body.add(0, newHead);
    
    // Remove tail (unless growing)
    body.remove(body.size() - 1);
  }

  /**
   * Increases the snake size by adding a new segment at the tail.
   */
  public void grow() {
    // Get the last segment (tail)
    Point tail = body.get(body.size() - 1);
    // Add a new segment at the same position as the tail
    body.add(new Point(tail));
  }

  /**
   * Gets the current head position of the snake.
   *
   * @return Point representing the head position
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Gets the current body segments of the snake.
   *
   * @return List of Points representing body segments
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }

  /**
   * Sets the next direction for the snake.
   *
   * @param keyCode the key code from the input
   */
  public void setDirection(int keyCode) {
    switch (keyCode) {
      case java.awt.event.KeyEvent.VK_UP:
        if (direction != Direction.DOWN) {
          nextDirection = Direction.UP;
        }
        break;
      case java.awt.event.KeyEvent.VK_DOWN:
        if (direction != Direction.UP) {
          nextDirection = Direction.DOWN;
        }
        break;
      case java.awt.event.KeyEvent.VK_LEFT:
        if (direction != Direction.RIGHT) {
          nextDirection = Direction.LEFT;
        }
        break;
      case java.awt.event.KeyEvent.VK_RIGHT:
        if (direction != Direction.LEFT) {
          nextDirection = Direction.RIGHT;
        }
        break;
    }
  }

  /**
   * Enum representing directions the snake can move.
   */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}