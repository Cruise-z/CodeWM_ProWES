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
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
  
  /// @brief Parameterized constructor
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructor initializes snake at origin with default length
  Snake();
  
  /// @brief Move the snake in the specified direction
  /// @param direction Direction to move the snake
  void Move(Direction direction);
  
  /// @brief Grow the snake by adding a new segment at the tail
  void Grow();
  
  /// @brief Get the current head position of the snake
  /// @return Position of the snake's head
  Position GetHeadPosition() const;
  
  /// @brief Get the current body positions of the snake
  /// @return Vector of positions representing the snake's body
  std::vector<Position> GetBodyPositions() const;
  
  /// @brief Check if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool HasCollisionWithSelf() const;

 private:
  /// @brief Vector storing the snake's body segments
  std::vector<Position> body_;
  
  /// @brief Current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_