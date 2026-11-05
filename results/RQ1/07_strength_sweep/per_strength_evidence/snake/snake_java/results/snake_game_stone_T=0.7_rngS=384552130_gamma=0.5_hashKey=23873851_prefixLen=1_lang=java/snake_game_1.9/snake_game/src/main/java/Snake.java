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
 * Snake represents the snake entity in the game, handling movement and growth.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private final List<Point> body;
  private Direction direction;
  private Direction nextDirection;
  private final int unitSize;

  /**
   * Constructor initializes the snake with default properties.
   *
   * @param unitSize the size of each unit of the snake
   */
  public Snake(int unitSize) {
    this.unitSize = unitSize;
    this.body = new ArrayList<>();
    this.direction = Direction.RIGHT;
    this.nextDirection = Direction.RIGHT;
    initializeBody();
  }

  /**
   * Initializes the snake's body at the starting position.
   */
  private void initializeBody() {
    // Start snake in the middle of the board
    int startX = 10 * unitSize;
    int startY = 10 * unitSize;
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * unitSize, startY));
    }
  }

  /**
   * Moves the snake in the current direction.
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
        newHead.y -= unitSize;
        break;
      case DOWN:
        newHead.y += unitSize;
        break;
      case LEFT:
        newHead.x -= unitSize;
        break;
      case RIGHT:
        newHead.x += unitSize;
        break;
    }
    
    // Add new head to the front
    body.add(0, newHead);
    
    // Remove tail (unless growing)
    body.remove(body.size() - 1);
  }

  /**
   * Makes the snake grow by adding a new segment at the tail.
   */
  public void grow() {
    // Add new segment at the tail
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
   * Sets the next direction for the snake.
   *
   * @param direction the new direction to set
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
   * Draws the snake on the game panel.
   *
   * @param g the Graphics object to use for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    
    // Draw each segment of the snake
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, unitSize, unitSize);
    }
    
    // Draw eyes on the head
    Point head = body.get(0);
    g.setColor(Color.BLACK);
    
    // Eye positions depend on direction
    int eyeSize = unitSize / 5;
    switch (direction) {
      case RIGHT:
        g.fillOval(head.x + unitSize - eyeSize * 2, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + unitSize - eyeSize * 2, head.y + unitSize - eyeSize * 2, eyeSize, eyeSize);
        break;
      case LEFT:
        g.fillOval(head.x + eyeSize, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + eyeSize, head.y + unitSize - eyeSize * 2, eyeSize, eyeSize);
        break;
      case UP:
        g.fillOval(head.x + eyeSize, head.y + eyeSize, eyeSize, eyeSize);
        g.fillOval(head.x + unitSize - eyeSize * 2, head.y + eyeSize, eyeSize, eyeSize);
        break;
      case DOWN:
        g.fillOval(head.x + eyeSize, head.y + unitSize - eyeSize * 2, eyeSize, eyeSize);
        g.fillOval(head.x + unitSize - eyeSize * 2, head.y + unitSize - eyeSize * 2, eyeSize, eyeSize);
        break;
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
   * Checks if the snake has collided with itself.
   *
   * @return true if the snake collides with itself, false otherwise
   */
  public boolean checkSelfCollision() {
    Point head = getHead();
    for (int i = 1; i < body.size(); i++) {
      if (head.equals(body.get(i))) {
        return true;
      }
    }
    return false;
  }

  /**
   * Gets the current length of the snake.
   *
   * @return the number of segments in the snake
   */
  public int getLength() {
    return body.size();
  }
}