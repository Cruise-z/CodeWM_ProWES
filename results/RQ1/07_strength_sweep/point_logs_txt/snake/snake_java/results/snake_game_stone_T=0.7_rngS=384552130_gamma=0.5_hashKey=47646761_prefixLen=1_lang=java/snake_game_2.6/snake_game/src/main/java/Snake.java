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
 * It handles movement, growth, and drawing of the snake.
 */
public class Snake {
  /** Enum representing the possible directions the snake can move. */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }

  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  // List to store the snake segments
  private final List<Point> body;
  private Direction direction;
  private Direction nextDirection;

  /**
   * Constructor for Snake class.
   * Initializes the snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    initializeBody();
  }

  /**
   * Initializes the snake body with default segments.
   */
  private void initializeBody() {
    // Start the snake in the center of the board
    int startX = 12 * UNIT_SIZE;  // Starting x position (center)
    int startY = 12 * UNIT_SIZE;  // Starting y position (center)
    
    // Create initial segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }

  /**
   * Moves the snake one unit in the current direction.
   */
  public void move() {
    // Update direction
    direction = nextDirection;
    
    // Get the head position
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
    
    // Add new head to the beginning of the body
    body.add(0, newHead);
    
    // Remove the tail segment
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the tail position
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at the tail position
    body.add(new Point(tail.x, tail.y));
  }

  /**
   * Sets the next direction for the snake.
   * Prevents 180-degree turns.
   *
   * @param direction The new direction to set
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
        (this.direction == Direction.DOWN && direction == Direction.UP) ||
        (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
        (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
      return;
    }
    
    this.nextDirection = direction;
  }

  /**
   * Checks if the snake has collided with itself.
   *
   * @return true if collision detected, false otherwise
   */
  public boolean checkSelfCollision() {
    Point head = body.get(0);
    // Check if head collides with any body segment
    for (int i = 1; i < body.size(); i++) {
      if (head.equals(body.get(i))) {
        return true;
      }
    }
    return false;
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    initializeBody();
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
  }

  /**
   * Draws the snake on the game board.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    
    // Draw each segment of the snake
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
    
    // Draw eyes on the head
    Point head = body.get(0);
    g.setColor(Color.BLACK);
    
    // Eye positions based on direction
    int eyeSize = UNIT_SIZE / 5;
    switch (direction) {
      case RIGHT:
        g.fillOval(head.x + UNIT_SIZE - eyeSize * 2, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + UNIT_SIZE - eyeSize * 2, head.y + UNIT_SIZE - eyeSize * 2, eyeSize, eyeSize);
        break;
      case LEFT:
        g.fillOval(head.x + eyeSize, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + eyeSize, head.y + UNIT_SIZE - eyeSize * 2, eyeSize, eyeSize);
        break;
      case UP:
        g.fillOval(head.x + eyeSize, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + UNIT_SIZE - eyeSize * 2, head.y + eyeSize, eyeSize, eyeSize);
        break;
      case DOWN:
        g.fillOval(head.x + eyeSize, head.y + UNIT_SIZE - eyeSize * 2, eyeSize, eyeSize);
        g.fillOval(head.x + UNIT_SIZE - eyeSize * 2, head.y + UNIT_SIZE - eyeSize * 2, eyeSize, eyeSize);
        break;
    }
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
   * @return List of Points representing the snake body
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }
}