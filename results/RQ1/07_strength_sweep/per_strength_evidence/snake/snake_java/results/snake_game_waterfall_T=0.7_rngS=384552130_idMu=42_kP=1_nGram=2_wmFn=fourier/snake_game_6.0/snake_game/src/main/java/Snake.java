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
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  // List to store the snake's body segments
  private List<Point> body;
  private Direction direction;
  private Direction nextDirection;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    body = new ArrayList<>();
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
    
    // Initialize snake body at the center of the board
    int centerX = 12 * UNIT_SIZE; // Assuming board width is 600, center is 300
    int centerY = 12 * UNIT_SIZE; // Assuming board height is 600, center is 300
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(centerX - i * UNIT_SIZE, centerY));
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
    
    // Add new head position
    body.add(0, newHead);
    
    // Remove tail segment
    body.remove(body.size() - 1);
  }

  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the current tail position
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at the tail position
    body.add(new Point(tail.x, tail.y));
  }

  /**
   * Sets the next direction for the snake.
   * Prevents 180-degree turns.
   *
   * @param keyCode the key code representing the desired direction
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
   * Enum representing the possible directions the snake can move.
   */
  enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}