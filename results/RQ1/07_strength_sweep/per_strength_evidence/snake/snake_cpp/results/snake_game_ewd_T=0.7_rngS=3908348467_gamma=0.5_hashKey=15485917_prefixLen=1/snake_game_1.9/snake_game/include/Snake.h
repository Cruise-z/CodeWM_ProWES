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

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 * It provides methods for moving the snake and growing it when it consumes food.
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
   * Updates the snake's position based on its current direction.
   * The snake's body follows the head position in the next frame.
   */
  void move();

  /**
   * @brief Grows the snake by one unit.
   * 
   * Increases the snake's length by appending a new segment to its body.
   * This method is typically called when the snake consumes food.
   * 
   * @return bool True if the snake grew successfully, false otherwise.
   */
  bool grow();

  /**
   * @brief Sets the snake's current direction.
   * 
   * @param direction The new direction for the snake (e.g., {1, 0} for right).
   */
  void setDirection(const std::pair<int, int>& direction);

  /**
   * @brief Gets the current position of the snake's head.
   * 
   * @return std::pair<int, int> The x,y coordinates of the snake's head.
   */
  std::pair<int, int> getPosition() const;

  /**
   * @brief Sets the snake's head position.
   * 
   * @param position The new head position as x,y coordinates.
   */
  void setPosition(const std::pair<int, int>& position);

  /**
   * @brief Gets the current length of the snake.
   * 
   * @return int The number of segments in the snake's body.
   */
  int getLength() const;

 private:
  // Snake properties
  std::vector<std::pair<int, int>> body_;
  std::pair<int, int> direction_;
  static constexpr int kDefaultLength = 3;
  static constexpr std::pair<int, int> kDefaultDirection = {0, 1};  // Up
};

#endif  // INCLUDE_SNAKE_H_