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

/// @brief Position structure for coordinates
struct Position {
  int x;
  int y;
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructor initializes snake at origin with initial length of 1
  Snake();
  
  /// @brief Move the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);
  
  /// @brief Grow the snake by adding a new segment at the tail
  void Grow();
  
  /// @brief Get the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;
  
  /// @brief Get all positions of the snake segments
  /// @return Vector of positions representing the snake
  std::vector<Position> GetPositions() const;
  
  /// @brief Check if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool CheckSelfCollision() const;

 private:
  /// @brief Vector storing all snake segment positions
  std::vector<Position> positions_;
  
  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_