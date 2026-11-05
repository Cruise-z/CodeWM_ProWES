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
 * Food represents the food entity in the game.
 * It handles generation and consumption of food.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private final Random random;

  /**
   * Constructor for Food class.
   * Initializes the food with a random position.
   */
  public Food() {
    this.random = new Random();
    this.position = new Point(0, 0);
    generate(null); // Generate initial position
  }

  /**
   * Generates a new position for the food.
   * Ensures the new position doesn't overlap with the snake.
   *
   * @param snake The snake object to avoid overlapping with
   */
  public void generate(Snake snake) {
    boolean validPosition = false;
    int x, y;
    
    while (!validPosition) {
      // Generate random position within the board
      x = random.nextInt(24) * UNIT_SIZE;  // 0 to 575
      y = random.nextInt(24) * UNIT_SIZE;  // 0 to 575
      
      // Check if position is valid (not on snake)
      if (snake == null || !isOnSnake(x, y, snake)) {
        validPosition = true;
        position.setLocation(x, y);
      }
    }
  }

  /**
   * Checks if the food position overlaps with any snake segment.
   *
   * @param x The x coordinate to check
   * @param y The y coordinate to check
   * @param snake The snake to check against
   * @return true if position is on snake, false otherwise
   */
  private boolean isOnSnake(int x, int y, Snake snake) {
    for (Point segment : snake.getBody()) {
      if (segment.x == x && segment.y == y) {
        return true;
      }
    }
    return false;
  }

  /**
   * Checks if the snake has eaten the food.
   *
   * @param snake The snake to check
   * @return true if snake head is at food position, false otherwise
   */
  public boolean isEaten(Snake snake) {
    Point head = snake.getHead();
    return head.x == position.x && head.y == position.y;
  }

  /**
   * Draws the food on the game board.
   *
   * @param g The graphics object to draw with
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
    
    // Draw border around the food
    g.setColor(Color.DARK_GRAY);
    g.drawOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }

  /**
   * Gets the current position of the food.
   *
   * @return The food position as a Point
   */
  public Point getPosition() {
    return new Point(position);
  }
}