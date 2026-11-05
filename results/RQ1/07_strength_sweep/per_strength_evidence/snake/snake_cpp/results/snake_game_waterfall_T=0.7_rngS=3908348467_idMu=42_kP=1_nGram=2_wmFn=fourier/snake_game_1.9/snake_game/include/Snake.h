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

/// @brief Represents a snake in the game
class Snake {
 public:
  /// @brief Direction the snake is moving
  enum class Direction {
    kUp,
    kDown,
    kLeft,
    kRight
  };

  /// @brief Construct a new Snake object
  Snake();

  /// @brief Move the snake in its current direction
  void Move();

  /// @brief Grow the snake by adding a new segment
  void Grow();

  /// @brief Set the snake's direction
  /// @param direction New direction to set
  void SetDirection(Direction direction);

  /// @brief Get the snake's current direction
  /// @return Current direction
  Direction GetDirection() const;

  /// @brief Get the snake's body segments
  /// @return Vector of positions representing the snake's body
  const std::vector<Map::Position>& GetBody() const;

  /// @brief Set the snake's head position
  /// @param position New head position
  void SetHeadPosition(const Map::Position& position);

  /// @brief Get the snake's head position
  /// @return Head position
  Map::Position GetHeadPosition() const;

 private:
  /// @brief Snake body segments
  std::vector<Map::Position> body_;

  /// @brief Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_