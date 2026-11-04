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
 * Food represents the food item in the game.
 * It handles generation and consumption of food.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private Point position;
  private Random random;

  /**
   * Initializes a new food item at a random position.
   */
  public Food() {
    random = new Random();
    generate(null);
  }

  /**
   * Generates a new food position.
   *
   * @param map the game map (not used in current implementation but kept for consistency)
   */
  public void generate(Map map) {
    // Generate random coordinates within the game board
    int maxX = 23; // Maximum x coordinate (based on 600x600 board with 25 unit size)
    int maxY = 23; // Maximum y coordinate
    
    int x = random.nextInt(maxX + 1) * UNIT_SIZE;
    int y = random.nextInt(maxY + 1) * UNIT_SIZE;
    
    position = new Point(x, y);
  }

  /**
   * Checks if the food has been eaten by the snake.
   *
   * @param headX x-coordinate of the snake's head
   * @param headY y-coordinate of the snake's head
   * @return true if the food position matches the snake's head position, false otherwise
   */
  public boolean isEaten(int headX, int headY) {
    return position.x == headX && position.y == headY;
  }

  /**
   * Draws the food on the game panel.
   *
   * @param g the graphics context to draw on
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
  }
}