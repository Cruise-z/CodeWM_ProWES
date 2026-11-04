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
 * @brief Direction enumeration for snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's position, movement, and growth logic.
 */
class Snake {
 public:
  /**
   * @brief Constructs a new Snake instance.
   * 
   * Initializes the snake with a single segment at the origin (0, 0).
   */
  Snake();

  /**
   * @brief Moves the snake in the specified direction.
   * 
   * Updates the snake's position by adding a new head segment in the given
   * direction and removing the tail segment.
   * 
   * @param direction The direction to move the snake
   */
  void Move(Direction direction);

  /**
   * @brief Increases the length of the snake by adding a new segment.
   * 
   * Adds a new segment to the end of the snake (tail position).
   */
  void Grow();

  /**
   * @brief Gets the current position of all snake segments.
   * 
   * @return A vector of pairs representing the (x, y) coordinates of each segment
   */
  const std::vector<std::pair<int, int>>& GetPosition() const;

 private:
  std::vector<std::pair<int, int>> position_;  ///< Vector storing the snake's segments
};

#endif  // INCLUDE_SNAKE_H_