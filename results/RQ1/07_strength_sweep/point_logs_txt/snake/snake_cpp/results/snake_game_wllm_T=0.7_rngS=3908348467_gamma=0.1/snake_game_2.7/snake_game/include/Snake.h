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

/// @brief Represents a point on the game grid
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Snake entity that handles movement and growth logic
class Snake {
 public:
  /// @brief Constructs a new Snake instance with initial position
  Snake();
  
  /// @brief Moves the snake one step in the current direction
  void move();
  
  /// @brief Grows the snake by adding a new segment at the tail
  void grow();
  
  /// @brief Gets the current head position of the snake
  /// @return The head position as a Point
  Point get_head() const;
  
  /// @brief Gets all segments of the snake
  /// @return Vector of Points representing each segment
  std::vector<Point> get_segments() const;
  
  /// @brief Sets the direction for the snake's next move
  /// @param dx Change in x coordinate (-1, 0, or 1)
  /// @param dy Change in y coordinate (-1, 0, or 1)
  void set_direction(int dx, int dy);
  
  /// @brief Checks if the snake has collided with itself
  /// @return True if collision occurred, false otherwise
  bool check_self_collision() const;

 private:
  /// @brief Vector storing all segments of the snake
  std::vector<Point> segments_;
  
  /// @brief Current direction of movement (dx, dy)
  std::pair<int, int> direction_;
};

#endif  // INCLUDE_SNAKE_H_