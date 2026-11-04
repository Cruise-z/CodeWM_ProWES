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
   * Direction enum represents the possible directions the snake can move.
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
    initializeBody();
  }

  /**
   * Initializes the snake's body at the starting position.
   */
  private void initializeBody() {
    int startX = 5 * UNIT_SIZE;
    int startY = 5 * UNIT_SIZE;
    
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
    
    // Calculate new head position based on direction
    Point newHead;
    switch (direction) {
      case UP:
        newHead = new Point(head.x, head.y - UNIT_SIZE);
        break;
      case DOWN:
        newHead = new Point(head.x, head.y + UNIT_SIZE);
        break;
      case LEFT:
        newHead = new Point(head.x - UNIT_SIZE, head.y);
        break;
      case RIGHT:
        newHead = new Point(head.x + UNIT_SIZE, head.y);
        break;
      default:
        newHead = new Point(head.x, head.y);
    }
    
    // Add new head position to body
    body.add(0, newHead);
    
    // Remove tail (last element) to simulate movement
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail.x, tail.y));
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
    initializeBody();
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
   * Draws the snake on the game panel.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    
    // Draw each segment of the snake body
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
    
    // Draw snake head differently
    g.setColor(Color.LIGHT_GRAY);
    Point head = body.get(0);
    g.fillRect(head.x, head.y, UNIT_SIZE, UNIT_SIZE);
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
   * @return List of Points representing the body segments
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }
}