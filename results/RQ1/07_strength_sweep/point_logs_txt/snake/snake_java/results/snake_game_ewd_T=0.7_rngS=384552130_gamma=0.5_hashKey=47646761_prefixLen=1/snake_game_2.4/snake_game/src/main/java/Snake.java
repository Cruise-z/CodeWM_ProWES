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
  
  // List to store the snake segments (x, y coordinates)
  private final List<Point> body;
  private Direction direction;
  private Direction nextDirection;

  /**
   * Constructor for Snake class.
   * Initializes the snake with a default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    
    // Initialize snake with default position
    reset();
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    
    // Start the snake in the middle of the board
    int startX = 12 * UNIT_SIZE;  // Starting x position (middle of board)
    int startY = 12 * UNIT_SIZE;  // Starting y position (middle of board)
    
    // Add initial segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
    
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
  }

  /**
   * Moves the snake one unit in its current direction.
   */
  public void move() {
    // Update direction to next direction
    direction = nextDirection;
    
    // Get the current head position
    Point head = body.get(0);
    
    // Calculate new head position based on direction
    Point newHead = new Point(head.x, head.y);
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
    
    // Add new head position to the beginning of the body
    body.add(0, newHead);
    
    // Remove the tail segment (last element) to simulate movement
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the tail position
    Point tail = body.get(body.size() - 1);
    
    // Add a new segment at the tail position
    body.add(new Point(tail.x, tail.y));
  }

  /**
   * Sets the next direction for the snake.
   * Prevents 180-degree turns.
   *
   * @param direction The desired direction to set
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
   * @return true if snake collides with itself, false otherwise
   */
  public boolean checkSelfCollision() {
    Point head = body.get(0);
    
    // Check if head collides with any body segment (excluding head itself)
    for (int i = 1; i < body.size(); i++) {
      if (head.equals(body.get(i))) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * Gets the current head position of the snake.
   *
   * @return The head position as a Point
   */
  public Point getHead() {
    return body.get(0);
  }

  /**
   * Gets the current body segments of the snake.
   *
   * @return List of body segments as Points
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }

  /**
   * Draws the snake on the screen.
   *
   * @param g The graphics object to draw with
   */
  public void draw(Graphics g) {
    // Draw each segment of the snake
    for (int i = 0; i < body.size(); i++) {
      Point segment = body.get(i);
      
      // Head is drawn in a different color
      if (i == 0) {
        g.setColor(Color.GREEN);
      } else {
        g.setColor(Color.LIGHT_GRAY);
      }
      
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }
}