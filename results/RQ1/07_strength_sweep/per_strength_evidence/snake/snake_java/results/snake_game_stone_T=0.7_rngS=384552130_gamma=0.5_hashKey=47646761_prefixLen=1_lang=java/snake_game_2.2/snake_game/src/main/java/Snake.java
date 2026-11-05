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
 * Snake represents the snake entity in the game, handling movement and growth.
 */
public class Snake {
  /** Enum representing the direction of the snake. */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  private final List<Point> body;
  private Direction direction;
  private Direction nextDirection;

  /**
   * Constructor initializes the snake with a default body and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    
    // Initialize snake body with default position
    initializeBody();
  }

  /**
   * Initializes the snake body with default segments.
   */
  private void initializeBody() {
    int startX = 5 * UNIT_SIZE;
    int startY = 5 * UNIT_SIZE;
    
    body.clear();
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }

  /**
   * Moves the snake one unit in its current direction.
   */
  public void move() {
    // Update direction
    direction = nextDirection;
    
    // Get current head position
    Point head = body.get(0);
    Point newHead = new Point(head);
    
    // Calculate new head position based on direction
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
    
    // Add new head to beginning of body
    body.add(0, newHead);
    
    // Remove tail segment
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the last segment (tail)
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at the same position as the tail
    body.add(new Point(tail));
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    initializeBody();
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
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
   * Gets the body segments of the snake.
   *
   * @return List of Points representing the snake body
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }

  /**
   * Sets the next direction for the snake.
   *
   * @param direction New direction to set
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
        (this.direction == Direction.DOWN && direction != Direction.UP) ||
        (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
        (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
      nextDirection = direction;
    }
  }
}