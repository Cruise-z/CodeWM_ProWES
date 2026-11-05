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
 * Snake represents the player-controlled snake in the game.
 */
public class Snake {
  /**
   * Direction enum representing possible directions the snake can move.
   */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;

  private final List<Point> body;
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
    int centerX = 300;
    int centerY = 300;
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(centerX - i * UNIT_SIZE, centerY));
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
    
    // Calculate new head position based on direction
    Point newHead = new Point(head.x, head.y);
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
    
    // Add new head position to front
    body.add(0, newHead);
    
    // Remove tail (since we're moving, not growing)
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get current tail position
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at tail position
    body.add(new Point(tail.x, tail.y));
  }

  /**
   * Sets the next direction for the snake to move.
   *
   * @param direction the new direction to set
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
        (this.direction == Direction.DOWN && direction != Direction.UP) ||
        (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
        (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
      this.nextDirection = direction;
    }
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    this.body.clear();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    
    // Reinitialize snake body at the center of the board
    int centerX = 300;
    int centerY = 300;
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(centerX - i * UNIT_SIZE, centerY));
    }
  }

  /**
   * Draws the snake on the game panel.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }

  /**
   * Gets the current head position of the snake.
   *
   * @return the head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Checks if the snake collides with itself.
   *
   * @return true if the snake collides with itself, false otherwise
   */
  public boolean collidesWithSelf() {
    Point head = getHead();
    for (int i = 1; i < body.size(); i++) {
      if (head.equals(body.get(i))) {
        return true;
      }
    }
    return false;
  }
}