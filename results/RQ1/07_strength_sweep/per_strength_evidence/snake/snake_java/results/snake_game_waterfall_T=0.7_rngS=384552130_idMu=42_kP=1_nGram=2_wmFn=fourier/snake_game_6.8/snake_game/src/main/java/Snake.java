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

/**
 * Snake entity that handles movement and growth logic.
 */
public class Snake {
  private static final int INITIAL_LENGTH = 3;
  private static final int UNIT_SIZE = 25;
  
  // Snake body segments represented as x,y coordinates
  private ArrayList<Integer> bodyX;
  private ArrayList<Integer> bodyY;
  private Direction direction;
  private int length;

  /**
   * Initializes a new snake with default position and direction.
   */
  public Snake() {
    bodyX = new ArrayList<>();
    bodyY = new ArrayList<>();
    direction = Direction.RIGHT;
    length = INITIAL_LENGTH;
    
    // Initialize snake body at the center of the board
    int startX = 12 * UNIT_SIZE; // Starting x coordinate
    int startY = 12 * UNIT_SIZE; // Starting y coordinate
    
    // Create initial body segments
    for (int i = 0; i < length; i++) {
      bodyX.add(startX - i * UNIT_SIZE);
      bodyY.add(startY);
    }
  }

  /**
   * Moves the snake in its current direction.
   */
  public void move() {
    // Shift all body segments except the head
    for (int i = length - 1; i > 0; i--) {
      bodyX.set(i, bodyX.get(i - 1));
      bodyY.set(i, bodyY.get(i - 1));
    }
    
    // Move the head according to current direction
    switch (direction) {
      case UP:
        bodyY.set(0, bodyY.get(0) - UNIT_SIZE);
        break;
      case DOWN:
        bodyY.set(0, bodyY.get(0) + UNIT_SIZE);
        break;
      case LEFT:
        bodyX.set(0, bodyX.get(0) - UNIT_SIZE);
        break;
      case RIGHT:
        bodyX.set(0, bodyX.get(0) + UNIT_SIZE);
        break;
    }
  }

  /**
   * Increases the snake's length by adding a new segment at the tail.
   */
  public void grow() {
    // Add a new segment at the tail position
    bodyX.add(bodyX.get(length - 1));
    bodyY.add(bodyY.get(length - 1));
    length++;
  }

  /**
   * Gets the x-coordinate of the snake's head.
   *
   * @return x-coordinate of head
   */
  public int getHeadX() {
    return bodyX.get(0);
  }

  /**
   * Gets the y-coordinate of the snake's head.
   *
   * @return y-coordinate of head
   */
  public int getHeadY() {
    return bodyY.get(0);
  }

  /**
   * Changes the snake's direction, but prevents 180-degree turns.
   *
   * @param direction new direction to set
   */
  public void setDirection(Direction direction) {
    // Prevent 180-degree turns (can't go opposite direction)
    if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
        (this.direction == Direction.DOWN && direction != Direction.UP) ||
        (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
        (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
      this.direction = direction;
    }
  }

  /**
   * Draws the snake on the game panel.
   *
   * @param g Graphics object for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.GREEN);
    // Draw each body segment
    for (int i = 0; i < length; i++) {
      g.fillRect(bodyX.get(i), bodyY.get(i), UNIT_SIZE, UNIT_SIZE);
    }
    
    // Draw head differently
    g.setColor(Color.LIGHT_GRAY);
    g.fillRect(bodyX.get(0), bodyY.get(0), UNIT_SIZE, UNIT_SIZE);
  }

  /**
   * Enum representing the four possible directions the snake can move.
   */
  enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}