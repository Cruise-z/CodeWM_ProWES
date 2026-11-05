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

/// @brief Direction enumeration for snake movement
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Position structure to represent coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Constructor for Position
  Position(int x_val, int y_val) : x(x_val), y(y_val) {}
  
  /// @brief Default constructor
  Position() : x(0), y(0) {}
};

/// @brief Snake entity class representing the player's snake
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();
  
  /// @brief Moves the snake in its current direction
  void Move();
  
  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();
  
  /// @brief Sets the snake's direction
  /// @param direction New direction for the snake
  void SetDirection(Direction direction);
  
  /// @brief Gets the snake's current direction
  /// @return Current direction of the snake
  Direction GetDirection() const;
  
  /// @brief Sets the snake's position
  /// @param position New position for the snake's head
  void SetPosition(const Position& position);
  
  /// @brief Gets the snake's head position
  /// @return Position of the snake's head
  Position GetHeadPosition() const;
  
  /// @brief Gets all positions of the snake segments
  /// @return Vector of positions representing the snake
  const std::vector<Position>& GetPositions() const;

 private:
  /// @brief Vector storing all positions of the snake segments
  std::vector<Position> positions_;
  
  /// @brief Current direction of the snake movement
  Direction direction_;
  
  /// @brief Initial size of the snake
  static constexpr int kInitialSize = 3;
};

#endif  // INCLUDE_SNAKE_H_