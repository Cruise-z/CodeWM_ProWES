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

/// @brief Direction enumeration for snake movement
enum class Direction : int8_t {
  UP = 0,
  DOWN = 1,
  LEFT = 2,
  RIGHT = 3
};

/// @brief Position structure to represent coordinates
struct Position {
  int16_t x;
  int16_t y;

  /// @brief Equality operator for Position
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Makes the snake grow by adding a new segment at the tail
  void Grow();

  /// @brief Gets the current head position of the snake
  /// @return The head position as a Position struct
  Position GetHeadPosition() const;

  /// @brief Gets the full body of the snake
  /// @return Vector of positions representing the snake's body
  std::vector<Position> GetBody() const;

 private:
  /// @brief Vector storing the snake's body segments
  std::vector<Position> body_;

  /// @brief Current direction of the snake movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_