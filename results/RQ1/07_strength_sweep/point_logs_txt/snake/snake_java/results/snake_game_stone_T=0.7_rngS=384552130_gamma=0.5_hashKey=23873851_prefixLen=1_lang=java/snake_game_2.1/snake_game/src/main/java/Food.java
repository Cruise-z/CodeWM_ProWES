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
import java.util.Random;

/**
 * Food represents the food entity in the game, handling generation and consumption.
 */
public class Food {
  private Point position;
  private final int unitSize;
  private final Random random;

  /**
   * Constructor initializes the food with default properties.
   *
   * @param unitSize the size of each unit in the game grid
   */
  public Food(int unitSize) {
    this.unitSize = unitSize;
    this.random = new Random();
    this.position = new Point(0, 0);
  }

  /**
   * Generates food at a random position that doesn't overlap with the snake.
   *
   * @param snake the snake object to avoid overlapping with
   * @param map the game map to determine valid positions
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random position within the game board
      int x = random.nextInt(map.getWidth() / unitSize) * unitSize;
      int y = random.nextInt(map.getHeight() / unitSize) * unitSize;
      
      // Check if the position is not occupied by the snake
      validPosition = !snake.getBody().contains(new Point(x, y));
      
      // Additional check to ensure position is within bounds
      if (validPosition) {
        position = new Point(x, y);
      }
    }
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snake the snake object to check against
   * @return true if the snake head is at the food position, false otherwise
   */
  public boolean consume(Snake snake) {
    return snake.getHead().equals(position);
  }

  /**
   * Draws the food on the game panel.
   *
   * @param g the Graphics object to use for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, unitSize, unitSize);
  }

  /**
   * Gets the current position of the food.
   *
   * @return the food position as a Point
   */
  public Point getPosition() {
    return position;
  }
}