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
 * Food entity that manages food generation and consumption.
 */
public class Food {
  private int x;
  private int y;
  private int boardWidth;
  private int boardHeight;
  private int unitSize;

  /**
   * Initializes the food with board dimensions and unit size.
   *
   * @param boardWidth the width of the game board
   * @param boardHeight the height of the game board
   * @param unitSize the size of each unit on the board
   */
  public Food(int boardWidth, int boardHeight, int unitSize) {
    this.boardWidth = boardWidth;
    this.boardHeight = boardHeight;
    this.unitSize = unitSize;
    generate();
  }

  /**
   * Generates food at a random location on the board.
   */
  public void generate() {
    // Calculate maximum coordinates based on board dimensions and unit size
    int maxX = boardWidth / unitSize - 1;
    int maxY = boardHeight / unitSize - 1;
    
    // Generate random coordinates within valid range
    x = (int) (Math.random() * (maxX + 1));
    y = (int) (Math.random() * (maxY + 1));
  }

  /**
   * Checks if the food has been eaten by the snake.
   *
   * @param headX the x-coordinate of the snake's head
   * @param headY the y-coordinate of the snake's head
   * @return true if the food is eaten, false otherwise
   */
  public boolean isEaten(int headX, int headY) {
    return (x == headX && y == headY);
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