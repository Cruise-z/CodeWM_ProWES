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
  UP,
  DOWN,
  LEFT,
  RIGHT
};

/// @brief Position structure to represent coordinates
struct Position {
  int x;
  int y;
  
  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial length of 1
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void move(Direction direction);

  /// @brief Grows the snake by one segment
  void grow();

  /// @brief Gets the current length of the snake
  /// @return The length of the snake
  size_t getLength() const;

  /// @brief Gets the current position of the snake's head
  /// @return The position of the snake's head
  Position getHeadPosition() const;

  /// @brief Sets the position of the snake's head
  /// @param position The new position for the snake's head
  void setPosition(const Position& position);

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The current direction of the snake
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_