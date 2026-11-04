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
 * Snake class implements snake movement and growth behavior.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  private List<Point> body;
  private int direction; // 0: up, 1: right, 2: down, 3: left
  
  /**
   * Constructor initializes the snake with default position and length.
   */
  public Snake() {
    this.body = new ArrayList<>();
    this.direction = 1; // Start moving to the right
    
    // Initialize snake body at the center of the board
    int startX = 12 * UNIT_SIZE; // Center x coordinate
    int startY = 12 * UNIT_SIZE; // Center y coordinate
    
    for (int i = 0; i < INITIAL_LENGTH; i++) {
      body.add(new Point(startX - i * UNIT_SIZE, startY));
    }
  }
  
  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    Point head = body.get(0);
    Point newHead = new Point(head);
    
    switch (direction) {
      case 0: // Up
        newHead.y -= UNIT_SIZE;
        break;
      case 1: // Right
        newHead.x += UNIT_SIZE;
        break;
      case 2: // Down
        newHead.y += UNIT_SIZE;
        break;
      case 3: // Left
        newHead.x -= UNIT_SIZE;
        break;
    }
    
    body.add(0, newHead);
    body.remove(body.size() - 1);
  }
  
  /**
   * Increases the snake length by adding a new segment at the tail.
   */
  public void grow() {
    Point tail = body.get(body.size() - 1);
    body.add(new Point(tail));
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
   * @return List of Points representing body segments
   */
  public List<Point> getBody() {
    return body;
  }
  
  /**
   * Sets the direction of the snake movement.
   *
   * @param keyCode the key code indicating direction
   */
  public void setDirection(int keyCode) {
    // Prevent 180-degree turns
    switch (keyCode) {
      case java.awt.event.KeyEvent.VK_UP:
        if (direction != 2) direction = 0;
        break;
      case java.awt.event.KeyEvent.VK_RIGHT:
        if (direction != 3) direction = 1;
        break;
      case java.awt.event.KeyEvent.VK_DOWN:
        if (direction != 0) direction = 2;
        break;
      case java.awt.event.KeyEvent.VK_LEFT:
        if (direction != 1) direction = 3;
        break;
    }
  }
}