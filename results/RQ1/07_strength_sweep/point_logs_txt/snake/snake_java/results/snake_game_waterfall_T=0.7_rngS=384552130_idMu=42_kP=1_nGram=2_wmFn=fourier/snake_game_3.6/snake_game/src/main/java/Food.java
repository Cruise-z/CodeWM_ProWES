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

/**
 * Food entity that handles generation and consumption logic.
 */
public class Food {
  private int x;
  private int y;
  private static final int UNIT_SIZE = 25;
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;

  /**
   * Initializes a new food item at a random location.
   */
  public Food() {
    generate();
  }

  /**
   * Generates a new food item at a random location on the board.
   */
  public void generate() {
    // Generate random coordinates within the board boundaries
    x = (int) (Math.random() * (BOARD_WIDTH / UNIT_SIZE)) * UNIT_SIZE;
    y = (int) (Math.random() * (BOARD_HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
  }

  /**
   * Checks if the food has been eaten by the snake.
   *
   * @param headX the x-coordinate of the snake's head
   * @param headY the y-coordinate of the snake's head
   * @return true if the food is at the snake's head position, false otherwise
   */
  public boolean isEaten(int headX, int headY) {
    return x == headX && y == headY;
  }

  /**
   * Gets the x-coordinate of the food.
   *
   * @return x-coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y-coordinate of the food.
   *
   * @return y-coordinate of the food
   */
  public int getY() {
    return y;
  }
}