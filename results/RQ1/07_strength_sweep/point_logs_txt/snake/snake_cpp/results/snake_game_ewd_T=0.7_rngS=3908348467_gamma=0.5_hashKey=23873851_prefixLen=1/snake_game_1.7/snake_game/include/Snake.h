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
#include <cstdint>

/// @brief Direction enum for snake movement
enum class Direction : int8_t {
  kUp = 0,
  kDown = 1,
  kLeft = 2,
  kRight = 3
};

/// @brief Position struct representing a coordinate on the game map
struct Position {
  int16_t x;
  int16_t y;
  
  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Snake entity class that manages snake movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default settings
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current position of the snake's head
  /// @return Position of the snake's head
  Position GetHeadPosition() const;

  /// @brief Gets the length of the snake
  /// @return Length of the snake
  size_t GetLength() const;

  /// @brief Sets the position of the snake's head
  /// @param position New head position
  void SetPosition(const Position& position);

  /// @brief Checks if the snake has collided with itself
  /// @return True if collision with self occurred, false otherwise
  bool CheckSelfCollision() const;

 private:
  /// @brief The body segments of the snake
  std::vector<Position> body_;

  /// @brief The direction the snake is currently moving
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_