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
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  // List to store the snake's body segments
  private List<Point> body;
  // Current direction of the snake
  private Direction direction;
  // Previous direction of the snake
  private Direction previousDirection;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    body = new ArrayList<>();
    // Initialize snake at the center of the board
    int startX = 12 * UNIT_SIZE; // Starting x coordinate
    int startY = 12 * UNIT_SIZE; // Starting y coordinate
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
    
    direction = Direction.RIGHT;
    previousDirection = direction;
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Store the current head position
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
    
    // Update previous direction
    previousDirection = direction;
    
    // Add new head position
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
    // Add a new segment at the tail position
    body.add(new Point(tail));
  }

  /**
   * Draws the snake on the game panel.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    // Draw each segment of the snake
    for (int i = 0; i < body.size(); i++) {
      Point segment = body.get(i);
      
      // Draw snake head differently
      if (i == 0) {
        g.setColor(Color.GREEN);
      } else {
        g.setColor(Color.LIGHT_GRAY);
      }
      
      // Draw the segment
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }

  /**
   * Gets the x-coordinate of the snake's head.
   *
   * @return x-coordinate of the head
   */
  public int getHeadX() {
    return body.get(0).x;
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of the head
   */
  public int getHeadY() {
    return body.get(0).y;
  }

  /**
   * Gets the current direction of the snake.
   *
   * @return current direction
   */
  public Direction getDirection() {
    return direction;
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction new direction
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
  }

  /**
   * Gets the previous direction of the snake.
   *
   * @return previous direction
   */
  public Direction getPreviousDirection() {
    return previousDirection;
  }

  /**
   * Gets the size of the snake.
   *
   * @return number of segments in the snake
   */
  public int getSize() {
    return body.size();
  }

  /**
   * Checks if the snake has collided with itself.
   *
   * @return true if collision detected, false otherwise
   */
  public boolean isCollidingWithSelf() {
    Point head = body.get(0);
    // Check if head collides with any body segment
    for (int i = 1; i < body.size(); i++) {
      if (head.equals(body.get(i))) {
        return true;
      }
    }
    return false;
  }
}