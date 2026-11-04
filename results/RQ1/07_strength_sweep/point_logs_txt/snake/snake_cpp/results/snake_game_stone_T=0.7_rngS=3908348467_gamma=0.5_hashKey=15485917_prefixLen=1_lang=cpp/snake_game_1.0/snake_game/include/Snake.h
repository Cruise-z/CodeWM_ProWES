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
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's head position
  /// @param position The new head position
  void SetPosition(const Position& position);

  /// @brief Gets the current head position of the snake
  /// @return The head position
  Position GetHeadPosition() const;

  /// @brief Gets the current body segments of the snake
  /// @return Vector of body positions
  std::vector<Position> GetBody() const;

  /// @brief Gets the current length of the snake
  /// @return The length of the snake
  size_t GetLength() const;

 private:
  /// @brief The body segments of the snake, including head
  std::vector<Position> body_;

  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_