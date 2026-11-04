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

/// @brief Enumeration of possible movement directions for the snake
enum class Direction {
  kUp,
  kDown,
  kLeft,
  kRight
};

/// @brief Represents a point in 2D space
struct Point {
  int x;
  int y;
  
  /// @brief Default constructor initializes to (0, 0)
  Point() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Point(int x, int y) : x(x), y(y) {}
};

/// @brief Snake entity class managing snake movement and growth
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default starting position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move the snake
  void Move(Direction direction);

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current position of the snake's head
  /// @return The position of the snake's head as a Point
  Point GetPosition() const;

  /// @brief Gets the current length of the snake
  /// @return The number of segments in the snake
  size_t GetLength() const;

  /// @brief Gets all positions of the snake segments
  /// @return A vector containing all segment positions
  std::vector<Point> GetSegments() const;

 private:
  /// @brief The snake's body segments, stored as points
  std::vector<Point> segments_;

  /// @brief The current direction of snake movement
  Direction current_direction_;
};

#endif  // INCLUDE_SNAKE_H_