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

/// @brief Direction enumeration for snake movement
enum class Direction {
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Construct a new Snake object with default length of 1
  Snake();

  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move
  void move(Direction direction);

  /// @brief Grow the snake by one segment
  void grow();

  /// @brief Get the current position of the snake's head
  /// @return Vector containing x and y coordinates
  std::vector<int> getPosition() const;

  /// @brief Set the position of the snake's head
  /// @param position Vector containing x and y coordinates
  void setPosition(const std::vector<int>& position);

  /// @brief Get the current length of the snake
  /// @return Length of the snake
  int getLength() const;

 private:
  /// @brief Snake body segments represented as vector of positions
  std::vector<std::vector<int>> body_;

  /// @brief Current direction of snake movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_