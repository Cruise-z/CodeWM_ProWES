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

/// @brief Represents a point coordinate on the game grid
struct Point {
  int32_t x;
  int32_t y;
  
  /// @brief Equality operator for Point
  bool operator==(const Point& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Snake entity class that manages snake position and movement
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default position and direction
  Snake();

  /// @brief Moves the snake one step in its current direction
  void Move();

  /// @brief Grows the snake by adding a new segment at the tail
  void Grow();

  /// @brief Sets the snake's current direction
  /// @param direction New direction to set
  void SetDirection(Direction direction);

  /// @brief Gets the snake's current direction
  /// @return Current direction of the snake
  Direction GetDirection() const;

  /// @brief Gets the snake's head position
  /// @return Position of the snake's head
  Point GetPosition() const;

  /// @brief Gets the snake's body segments
  /// @return Vector of body segment positions
  const std::vector<Point>& GetBody() const;

  /// @brief Sets the snake's head position
  /// @param position New head position
  void SetPosition(const Point& position);

 private:
  /// @brief Current direction of the snake
  Direction direction_;

  /// @brief Head position of the snake
  Point head_;

  /// @brief Body segments of the snake
  std::vector<Point> body_;
};

#endif  // INCLUDE_SNAKE_H_