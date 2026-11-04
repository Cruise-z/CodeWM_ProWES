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

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Snake entity class that handles movement and growth logic
class Snake {
 public:
  /// @brief Constructs a new Snake instance with default settings
  Snake();

  /// @brief Moves the snake in the specified direction
  /// @param direction The direction to move (e.g., {0, 1} for right)
  void move(const Point& direction);

  /// @brief Makes the snake grow by one segment
  void grow();

  /// @brief Gets the current position of the snake's head
  /// @return The head position as a Point
  Point getHeadPosition() const;

  /// @brief Gets the current size of the snake
  /// @return The number of segments in the snake
  int getSize() const;

  /// @brief Sets the initial position of the snake
  /// @param position The starting position as a Point
  void setPosition(const Point& position);

 private:
  /// @brief The body segments of the snake
  std::vector<Point> body_;

  /// @brief The current direction of movement
  Point direction_;
};

#endif  // INCLUDE_SNAKE_H_