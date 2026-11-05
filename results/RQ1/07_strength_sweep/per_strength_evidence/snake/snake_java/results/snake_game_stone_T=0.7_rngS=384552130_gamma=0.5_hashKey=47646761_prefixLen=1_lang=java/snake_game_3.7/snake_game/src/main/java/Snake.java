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
  
  // List to store snake body parts
  private final List<Point> body;
  
  // Current direction of the snake
  private Direction direction;
  
  // Previous direction to prevent 180-degree turns
  private Direction previousDirection;

  /**
   * Constructor for Snake class.
   * Initializes the snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.previousDirection = Direction.RIGHT;
    
    // Initialize snake with default position
    initializeDefaultPosition();
  }

  /**
   * Initializes the snake at the default starting position.
   */
  private void initializeDefaultPosition() {
    // Start in the middle of the board
    int startX = 12 * UNIT_SIZE;  // 12 units from left
    int startY = 12 * UNIT_SIZE;  // 12 units from top
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }

  /**
   * Moves the snake in the current direction.
   * Each segment follows the segment in front of it.
   */
  public void move() {
    // Save the current head position
    Point head = new Point(body.get(0));
    
    // Move head based on direction
    switch (direction) {
      case UP:
        head.y -= UNIT_SIZE;
        break;
      case DOWN:
        head.y += UNIT_SIZE;
        break;
      case LEFT:
        head.x -= UNIT_SIZE;
        break;
      case RIGHT:
        head.x += UNIT_SIZE;
        break;
    }
    
    // Add new head position
    body.add(0, head);
    
    // Remove tail segment (unless growing)
    body.remove(body.size() - 1);
    
    // Update previous direction
    previousDirection = direction;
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
    body.clear();
    direction = Direction.RIGHT;
    previousDirection = Direction.RIGHT;
    initializeDefaultPosition();
  }

  /**
   * Sets the direction of the snake.
   * Prevents 180-degree turns.
   *
   * @param direction New direction for the snake
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction.UP && previousDirection != Direction.DOWN) ||
        (direction == Direction.DOWN && previousDirection != Direction.UP) ||
        (direction == Direction.LEFT && previousDirection != Direction.RIGHT) ||
        (direction == Direction.RIGHT && previousDirection != Direction.LEFT)) {
      this.direction = direction;
    }
  }

  /**
   * Checks if the snake has collided with itself.
   *
   * @return true if snake collides with itself, false otherwise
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
   * @return List of Points representing body segments
   */
  public List<Point> getBody() {
    return new ArrayList<>(body);
  }

  /**
   * Draws the snake on the screen.
   *
   * @param g The Graphics object used for drawing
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