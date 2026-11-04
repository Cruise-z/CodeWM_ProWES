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

/// @brief Represents the snake entity in the game
class Snake {
 public:
  /// @brief Direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };

  /// @brief Constructs a new Snake instance
  Snake();

  /// @brief Moves the snake one step in its current direction
  void move();

  /// @brief Makes the snake grow by one segment
  void grow();

  /// @brief Sets the snake's current direction
  /// @param direction New direction for the snake
  void setDirection(Direction direction);

  /// @brief Gets the snake's current direction
  /// @return Current direction of the snake
  Direction getDirection() const;

  /// @brief Gets the snake's position
  /// @return Vector containing the snake's head position
  std::vector<int> getPosition() const;

  /// @brief Sets the snake's position
  /// @param position New position for the snake's head
  void setPosition(const std::vector<int>& position);

  /// @brief Gets the snake's size
  /// @return Size of the snake
  int getSize() const;

 private:
  /// @brief Current direction of the snake
  Direction direction_;

  /// @brief Position of the snake's head
  std::vector<int> position_;

  /// @brief Size of the snake
  int size_;
};

#endif  // INCLUDE_SNAKE_H_