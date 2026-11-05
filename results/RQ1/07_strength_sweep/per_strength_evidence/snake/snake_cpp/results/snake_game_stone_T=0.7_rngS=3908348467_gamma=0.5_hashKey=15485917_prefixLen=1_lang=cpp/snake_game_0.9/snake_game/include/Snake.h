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

/// @brief Point structure to represent coordinates
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial position
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move
  void Move(Direction direction);

  /// @brief Grows the snake by adding a segment at the tail
  void Grow();

  /// @brief Gets the current position of the snake's head
  /// @return The head position as a Point
  Point GetHeadPosition() const;

  /// @brief Sets the snake's head position
  /// @param position The new head position
  void SetPosition(const Point& position);

  /// @brief Gets all segments of the snake
  /// @return Vector of points representing each segment
  std::vector<Point> GetSegments() const;

  /// @brief Checks if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool CheckSelfCollision() const;

 private:
  /// @brief The snake segments represented as points
  std::vector<Point> segments_;

  /// @brief Current direction of movement
  Direction direction_;
};

#endif  // INCLUDE_SNAKE_H_