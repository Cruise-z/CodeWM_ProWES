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
  // Previous direction to prevent 180-degree turns
  private Direction previousDirection;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.previousDirection = Direction.RIGHT;
    
    // Initialize snake body at the center of the board
    int centerX = 12 * UNIT_SIZE; // Assuming board width is 600, center is 300, divided by unit size 25 = 12
    int centerY = 12 * UNIT_SIZE; // Same for height
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(centerX - i * UNIT_SIZE, centerY));
    }
  }

  /**
   * Moves the snake in its current direction.
   * Each segment follows the segment in front of it.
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
    
    // Remove tail segment (unless growing)
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the position of the last segment
    Point tail = body.get(body.size() - 1);
    // Add a new segment at the tail position
    body.add(new Point(tail));
  }

  /**
   * Draws the snake on the game panel.
   *
   * @param g the graphics context to draw on
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }

  /**
   * Gets the x-coordinate of the snake's head.
   *
   * @return x-coordinate of head
   */
  public int getHeadX() {
    return body.get(0).x;
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of head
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
}