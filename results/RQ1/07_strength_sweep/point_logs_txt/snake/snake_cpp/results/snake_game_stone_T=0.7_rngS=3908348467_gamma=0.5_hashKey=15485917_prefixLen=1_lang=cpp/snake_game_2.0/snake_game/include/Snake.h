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
#include "Point.h"

/// @brief Represents a point in the game grid
struct Point {
  int x;
  int y;
  
  /// @brief Equality operator for Point comparison
  bool operator==(const Point& other) const {
    return x == other.x && y == other.y;
  }
};

/// @brief Snake entity class representing the player's snake
class Snake {
 public:
  /// @brief Constructs a new Snake instance at the given starting position
  /// @param start_position The initial position of the snake's head
  explicit Snake(const Point& start_position);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets the position of the snake's head
  /// @return The head position as a Point
  Point GetHead() const;

  /// @brief Gets all positions occupied by the snake
  /// @return Vector of Points representing snake segments
  std::vector<Point> GetSegments() const;

 private:
  /// @brief The snake's body segments, stored with head at index 0
  std::vector<Point> segments_;

  /// @brief Current direction of snake movement
  enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
  };
  
  /// @brief Current movement direction
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_