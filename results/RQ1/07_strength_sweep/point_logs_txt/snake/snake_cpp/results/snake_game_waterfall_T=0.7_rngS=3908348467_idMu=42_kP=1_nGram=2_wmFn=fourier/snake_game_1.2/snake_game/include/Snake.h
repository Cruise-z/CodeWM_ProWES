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
#include "Map.h"

/// @brief Direction of snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Construct a new Snake object
  Snake();

  /// @brief Move the snake in the current direction
  void Move();

  /// @brief Grow the snake by one segment
  void Grow();

  /// @brief Get the current length of the snake
  /// @return Length of the snake
  int GetLength() const;

  /// @brief Set the snake's position
  /// @param position New position as a vector of two integers {x, y}
  void SetPosition(const std::vector<int>& position);

  /// @brief Get the snake's current position
  /// @return Position as a vector of two integers {x, y}
  std::vector<int> GetPosition() const;

 private:
  /// @brief Current position of the snake's head
  std::vector<int> position_;

  /// @brief Current length of the snake
  int length_;

  /// @brief Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_