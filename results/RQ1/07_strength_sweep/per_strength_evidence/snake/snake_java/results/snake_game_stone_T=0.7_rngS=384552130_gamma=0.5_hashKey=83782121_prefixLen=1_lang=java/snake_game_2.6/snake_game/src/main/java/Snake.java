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
 * It handles the snake's movement, growth, and body management.
 */
public class Snake {
  /** Enum representing the possible directions the snake can move. */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final int INITIAL_X = 75;
  private static final int INITIAL_Y = 75;
  
  private final List<Point> body;
  private Direction direction;
  private Direction nextDirection;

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
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
    
    // Initialize snake body with fixed length
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(INITIAL_X - i * 25, INITIAL_Y));
    }
  }

  /**
   * Moves the snake in the current direction.
   * Updates the position of each segment based on the previous segment's position.
   */
  public void move() {
    // Update direction
    direction = nextDirection;
    
    // Get the head position
    Point head = body.get(0);
    Point newHead = new Point(head);
    
    // Calculate new head position based on direction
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
    
    // Add new head position
    body.add(0, newHead);
    
    // Remove tail segment
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the tail position
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at tail position
    body.add(new Point(tail));
  }

  /**
   * Sets the next direction for the snake.
   * Prevents 180-degree turns.
   *
   * @param direction The new direction to set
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

  /**
   * Gets the current body segments of the snake.
   *
   * @return A list of points representing the snake's body segments
   */
  public List<Point> getBody() {
    return body;
  }

  /**
   * Gets the x-coordinate of the snake's head.
   *
   * @return The x-coordinate of the head
   */
  public int getHeadX() {
    return body.get(0).x;
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return The y-coordinate of the head
   */
  public int getHeadY() {
    return body.get(0).y;
  }
}