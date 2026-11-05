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

/// @brief Represents a 2D coordinate
struct Point {
  int32_t x;
  int32_t y;
  
  /// @brief Equality operator for Point
  bool operator==(const Point& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Direction of snake movement
enum class Direction : int8_t {
  kUp = 0,
  kDown = 1,
  kLeft = 2,
  kRight = 3
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial position
  explicit Snake(const Point& initial_position = {0, 0});

  /// @brief Moves the snake in the current direction
  void Move();

  /// @brief Grows the snake by adding a segment at the tail
  void Grow();

  /// @brief Sets the direction of the snake
  /// @param direction New direction for the snake
  void SetDirection(Direction direction);

  /// @brief Gets the current direction of the snake
  /// @return Current direction of the snake
  Direction GetDirection() const;

  /// @brief Gets the head position of the snake
  /// @return Head position of the snake
  Point GetHeadPosition() const;

  /// @brief Gets all positions of the snake segments
  /// @return Vector of all snake segment positions
  std::vector<Point> GetSegments() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool HasCollisionWithSelf() const;

 private:
  /// @brief Current direction of the snake
  Direction direction_;

  /// @brief Vector storing all snake segment positions
  std::vector<Point> segments_;

  /// @brief Checks if a given position is occupied by any snake segment
  /// @param position Position to check
  /// @return True if position is occupied, false otherwise
  bool IsPositionOccupied(const Point& position) const;
};

#endif  // INCLUDE_SNAKE_H_