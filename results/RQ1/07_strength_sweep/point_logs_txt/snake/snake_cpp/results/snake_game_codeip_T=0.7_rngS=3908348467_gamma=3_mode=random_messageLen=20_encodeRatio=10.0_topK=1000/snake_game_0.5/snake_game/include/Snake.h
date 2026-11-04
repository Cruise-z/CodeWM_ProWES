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

/// @brief Represents a snake entity in the game
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position
  Snake();

  /// @brief Moves the snake in the current direction
  void move();

  /// @brief Grows the snake by adding a new segment at the tail
  void grow();

  /// @brief Sets the snake's head position
  /// @param position New head position as (x, y) pair
  void set_position(std::pair<int, int> position);

  /// @brief Gets the snake's body segments
  /// @return Vector of positions representing each segment
  std::vector<std::pair<int, int>> get_body() const;

 private:
  /// @brief Snake body segments represented as (x, y) coordinates
  std::vector<std::pair<int, int>> body_;

  /// @brief Current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_