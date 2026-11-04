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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <utility>
#include <vector>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement logic.
 * It provides methods to move the snake in different directions and grow
 * when it consumes food.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a default starting position and length.
   */
  Snake();

  /**
   * @brief Moves the snake one step in the current direction.
   * 
   * Updates the snake's body positions by shifting them forward and adding
   * a new head position based on the current direction.
   */
  void move();

  /**
   * @brief Grows the snake by adding a new segment at the tail.
   * 
   * This method should be called when the snake consumes food to increase
   * its length.
   */
  void grow();

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's head
   */
  std::pair<int, int> getHeadPosition() const;

  /**
   * @brief Gets the current position of the snake's tail.
   * 
   * @return std::pair<int, int> The x and y coordinates of the snake's tail
   */
  std::pair<int, int> getTailPosition() const;

  /**
   * @brief Gets the entire body of the snake.
   * 
   * @return std::vector<std::pair<int, int>> Vector containing all body segments
   */
  std::vector<std::pair<int, int>> getBody() const;

  /**
   * @brief Sets the snake's current direction.
   * 
   * @param direction The new direction for the snake (1 for up, -1 for down, 
   *                  10 for right, -10 for left)
   */
  void setDirection(int direction);

  /**
   * @brief Gets the snake's current direction.
   * 
   * @return int The current direction of the snake
   */
  int getDirection() const;

  /**
   * @brief Sets the snake's head position directly.
   * 
   * @param position The new head position as (x, y) coordinates
   */
  void setPosition(std::pair<int, int> position);

 private:
  /// @brief The body segments of the snake represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  /// @brief The current direction of the snake's movement
  int direction_;
};

#endif  // INCLUDE_SNAKE_H_