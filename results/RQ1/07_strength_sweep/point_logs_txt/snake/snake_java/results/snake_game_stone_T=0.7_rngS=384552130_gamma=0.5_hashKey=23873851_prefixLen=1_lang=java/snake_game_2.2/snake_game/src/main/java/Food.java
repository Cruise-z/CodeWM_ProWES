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
 * Food represents the food item that the snake can consume to grow and increase score.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    this.position = new Point(0, 0);
  }

  /**
   * Generates a new food position that does not overlap with the snake.
   *
   * @param snake the snake object to avoid overlapping with
   * @param map the game map to ensure food is within bounds
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random position within map boundaries
      int x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
      int y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
      
      // Check if position overlaps with snake
      validPosition = !snake.getBody().contains(new Point(x, y));
      
      // Additional check to ensure position is within map bounds
      if (validPosition) {
        validPosition = map.isInBounds(x, y);
      }
    }
    
    position.setLocation(x, y);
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
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }

  /**
   * Gets the current position of the food.
   *
   * @return the position as a Point
   */
  public Point getPosition() {
    return new Point(position);
  }
}