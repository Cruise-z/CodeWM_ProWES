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
  }

  /**
   * Generates food at a random position that does not collide with the snake.
   *
   * @param snake The snake object to avoid when generating food
   */
  public void generate(Snake snake) {
    boolean validPosition = false;
    while (!validPosition) {
      // Generate random x and y coordinates within the board boundaries
      int x = random.nextInt(24) * UNIT_SIZE;  // 0 to 575 (24 units of 25px)
      int y = random.nextInt(24) * UNIT_SIZE;  // 0 to 575 (24 units of 25px)
      
      // Create a temporary point for checking
      Point newPoint = new Point(x, y);
      
      // Check if this position collides with any snake segment
      validPosition = true;
      for (Point segment : snake.getBody()) {
        if (segment.equals(newPoint)) {
          validPosition = false;
          break;
        }
      }
      
      // If no collision, set this as the food position
      if (validPosition) {
        position = newPoint;
      }
    }
  }

  /**
   * Checks if the snake has eaten the food.
   *
   * @param snake The snake object to check against
   * @return true if snake head is at the same position as food, false otherwise
   */
  public boolean isEaten(Snake snake) {
    return snake.getHead().equals(position);
  }

  /**
   * Draws the food on the screen.
   *
   * @param g The graphics object to draw with
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}