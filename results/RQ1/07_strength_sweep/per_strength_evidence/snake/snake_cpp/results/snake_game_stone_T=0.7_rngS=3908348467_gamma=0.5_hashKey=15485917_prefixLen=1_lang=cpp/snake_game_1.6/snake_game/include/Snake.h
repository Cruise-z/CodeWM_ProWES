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
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity class
class Snake {
 public:
  /// @brief Constructs a new Snake instance
  /// @param initial_position Initial head position of the snake
  explicit Snake(const Point& initial_position);

  /// @brief Moves the snake one step in the current direction
  void Move();

  /// @brief Makes the snake grow by one segment
  void Grow();

  /// @brief Gets the current length of the snake
  /// @return Length of the snake
  size_t GetLength() const;

  /// @brief Gets the head position of the snake
  /// @return Head position as Point
  Point GetHead() const;

  /// @brief Gets the full body of the snake
  /// @return Vector of Points representing the snake's body
  std::vector<Point> GetBody() const;

  /// @brief Sets the direction for the snake's movement
  /// @param dx Change in x coordinate
  /// @param dy Change in y coordinate
  void SetDirection(int dx, int dy);

 private:
  /// @brief The body of the snake, represented as a vector of points
  std::vector<Point> body_;

  /// @brief Current movement direction of the snake
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_