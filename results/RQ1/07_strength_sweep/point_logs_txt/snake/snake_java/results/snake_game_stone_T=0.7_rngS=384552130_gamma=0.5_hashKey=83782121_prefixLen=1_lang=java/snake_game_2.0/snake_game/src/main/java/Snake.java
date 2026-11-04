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
 * It handles snake movement, growth, and drawing.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  private final List<Point> body;
  private Direction direction;
  private Point head;

  /**
   * Constructor initializes the snake with default values.
   */
  public Snake() {
    body = new ArrayList<>();
    reset();
  }

  /**
   * Resets the snake to its initial state.
   */
  public void reset() {
    body.clear();
    // Initialize snake at center of board
    int startX = 300;
    int startY = 300;
    
    head = new Point(startX, startY);
    body.add(head);
    
    // Add initial body segments
    for (int i = 1; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX, startY + i * UNIT_SIZE));
    }
    
    direction = Direction.RIGHT;
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Calculate new head position based on direction
    Point newHead = new Point(head);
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
    
    // Update head position
    head = newHead;
    
    // Shift body segments
    for (int i = body.size() - 1; i > 0; i--) {
      body.set(i, new Point(body.get(i - 1)));
    }
    
    // Update head position in body list
    body.set(0, head);
  }

  /**
   * Makes the snake grow by adding a new segment at the tail.
   */
  public void grow() {
    // Add new segment at the tail
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
  }

  /**
   * Sets the direction of the snake.
   *
   * @param direction The new direction for the snake
   */
  public void setDirection(Direction direction) {
    this.direction = direction;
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
   * Gets the head position of the snake.
   *
   * @return The head position as a Point
   */
  public Point getHead() {
    return head;
  }

  /**
   * Gets the body segments of the snake.
   *
   * @return A list of points representing the snake's body
   */
  public List<Point> getBody() {
    return body;
  }

  /**
   * Draws the snake on the screen.
   *
   * @param g The graphics context to draw on
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    for (Point segment : body) {
      g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
    }
  }
}