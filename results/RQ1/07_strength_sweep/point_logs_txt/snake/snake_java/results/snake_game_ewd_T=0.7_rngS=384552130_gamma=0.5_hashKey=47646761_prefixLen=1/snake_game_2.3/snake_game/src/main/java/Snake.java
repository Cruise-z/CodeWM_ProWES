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
  // Next direction to avoid invalid turns
  private Direction nextDirection;
  
  /**
   * Constructor for Snake class.
   * Initializes the snake with default position and direction.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    
    // Initialize snake at the center of the board
    int startX = 12 * UNIT_SIZE;
    int startY = 12 * UNIT_SIZE;
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }
  
  /**
   * Moves the snake in the current direction.
   * Updates the position of each body segment.
   */
  public void move() {
    // Update direction to next direction if valid
    if (isValidTurn(direction, nextDirection)) {
      direction = nextDirection;
    }
    
    // Get the current head position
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
    
    // Add new head position to beginning of body list
    body.add(0, newHead);
    
    // Remove tail segment (last element) to simulate movement
    body.remove(body.size() - 1);
  }
  
  /**
   * Checks if a turn from current direction to next direction is valid.
   * Prevents 180-degree turns which would cause immediate collision.
   *
   * @param current The current direction of the snake
   * @param next The intended next direction
   * @return true if the turn is valid, false otherwise
   */
  private boolean isValidTurn(Direction current, Direction next) {
    return !(current == Direction.UP && next == Direction.DOWN) &&
           !(current == Direction.DOWN && next == Direction.UP) &&
           !(current == Direction.LEFT && next == Direction.RIGHT) &&
           !(current == Direction.RIGHT && next == Direction.LEFT);
  }
  
  /**
   * Increases the length of the snake by adding a new segment at the tail.
   */
  public void grow() {
    // Get the last segment (tail)
    Point tail = body.get(body.size() - 1);
    
    // Add new segment at the same position as the tail
    body.add(new Point(tail.x, tail.y));
  }
  
  /**
   * Resets the snake to its initial state.
   * Clears the body and reinitializes it.
   */
  public void reset() {
    body.clear();
    
    // Reinitialize snake at the center of the board
    int startX = 12 * UNIT_SIZE;
    int startY = 12 * UNIT_SIZE;
    
    // Create initial body segments
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
    
    direction = Direction.RIGHT;
    nextDirection = Direction.RIGHT;
  }
  
  /**
   * Sets the next direction for the snake.
   * This will be applied during the next move operation.
   *
   * @param direction The desired direction for the next move
   */
  public void setDirection(Direction direction) {
    this.nextDirection = direction;
  }
  
  /**
   * Gets the current direction of the snake.
   *
   * @return The current direction
   */
  public Direction getDirection() {
    return direction;
  }
  
  /**
   * Gets the list of body segments.
   *
   * @return The list of points representing the snake's body
   */
  public List<Point> getBody() {
    return body;
  }
  
  /**
   * Draws the snake on the game board.
   *
   * @param g The graphics object to draw with
   */
  public void draw(Graphics g) {
    // Draw each segment of the snake
    for (int i = 0; i < body.size(); i++) {
      Point segment = body.get(i);
      
      // Head is drawn differently
      if (i == 0) {
        g.setColor(Color.GREEN);
      } else {
        g.setColor(Color.LIGHT_GRAY);
      }
      
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }
}