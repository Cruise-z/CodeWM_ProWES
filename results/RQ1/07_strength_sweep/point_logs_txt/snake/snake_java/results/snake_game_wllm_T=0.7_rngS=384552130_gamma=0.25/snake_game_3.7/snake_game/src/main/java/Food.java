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
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
  private int x;
  private int y;
  private static final int UNIT_SIZE = 25;
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int MAX_X = BOARD_WIDTH / UNIT_SIZE - 1;
  private static final int MAX_Y = BOARD_HEIGHT / UNIT_SIZE - 1;

  /**
   * Constructor for the Food class.
   * Initializes food position.
   */
  public Food() {
    generate();
  }

  /**
   * Generates a new random position for the food.
   */
  public void generate() {
    // Generate random coordinates within the board boundaries
    x = (int) (Math.random() * MAX_X);
    y = (int) (Math.random() * MAX_Y);
  }

  /**
   * Checks if the snake has consumed the food.
   *
   * @param snakeHeadX The x-coordinate of the snake's head
   * @param snakeHeadY The y-coordinate of the snake's head
   * @return true if the snake has consumed the food, false otherwise
   */
  public boolean consume(int snakeHeadX, int snakeHeadY) {
    return (snakeHeadX == x && snakeHeadY == y);
  }

  /**
   * Gets the x-coordinate of the food.
   *
   * @return The x-coordinate of the food
   */
  public int getX() {
    return x;
  }

  /**
   * Gets the y-coordinate of the food.
   *
   * @return The y-coordinate of the food
   */
  public int getY() {
    return y;
  }
}