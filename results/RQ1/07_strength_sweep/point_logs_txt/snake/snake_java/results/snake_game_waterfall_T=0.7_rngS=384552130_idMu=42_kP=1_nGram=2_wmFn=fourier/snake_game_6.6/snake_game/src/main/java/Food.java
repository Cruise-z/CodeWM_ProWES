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
 * Food entity that handles generation and consumption logic.
 */
public class Food {
  private static final int UNIT_SIZE = 25;
  private int x;
  private int y;
  private Random random;

  /**
   * Initializes a new food item at a random location.
   */
  public Food() {
    random = new Random();
    generate(new Map());
  }

  /**
   * Generates a new food item at a random location on the map.
   *
   * @param map the game map to generate food on
   */
  public void generate(Map map) {
    // Generate random coordinates within the bounds of the map
    x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
    y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
  }

  /**
   * Checks if the food has been eaten by the snake.
   *
   * @param snakeHeadX x-coordinate of the snake's head
   * @param snakeHeadY y-coordinate of the snake's head
   * @return true if the food is at the snake's head position, false otherwise
   */
  public boolean isEaten(int snakeHeadX, int snakeHeadY) {
    return x == snakeHeadX && y == snakeHeadY;
  }

  /**
   * Draws the food on the game panel.
   *
   * @param g graphics context for drawing
   */
  public void draw(Graphics g) {
    g.setColor(Color.RED);
    g.fillOval(x, y, UNIT_SIZE, UNIT_SIZE);
  }
}