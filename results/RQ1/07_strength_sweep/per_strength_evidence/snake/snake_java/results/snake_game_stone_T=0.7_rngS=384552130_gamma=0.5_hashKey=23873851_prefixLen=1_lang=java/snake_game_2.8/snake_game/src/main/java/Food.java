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
   * Generates a new food position that does not overlap with the snake or map boundaries.
   *
   * @param snake the snake object to avoid overlapping with
   * @param map the game map to ensure food stays within bounds
   */
  public void generate(Snake snake, Map map) {
    boolean validPosition = false;
    while (!validPosition) {
      int x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
      int y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
      
      // Check if the generated position overlaps with snake body
      boolean overlapsWithSnake = false;
      for (Point segment : snake.getBody()) {
        if (segment.x == x && segment.y == y) {
          overlapsWithSnake = true;
          break;
        }
      }
      
      // Check if the position is within map boundaries
      if (!overlapsWithSnake && map.isWithinBounds(x, y)) {
        position = new Point(x, y);
        validPosition = true;
      }
    }
  }

  /**
   * Checks if the snake has eaten the food.
   *
   * @param snake the snake object to check against
   * @return true if the snake head is at the same position as the food, false otherwise
   */
  public boolean isEaten(Snake snake) {
    Point head = snake.getHead();
    return head.x == position.x && head.y == position.y;
  }

  /**
   * Draws the food on the game panel.
   *
   * @param g Graphics object used for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}