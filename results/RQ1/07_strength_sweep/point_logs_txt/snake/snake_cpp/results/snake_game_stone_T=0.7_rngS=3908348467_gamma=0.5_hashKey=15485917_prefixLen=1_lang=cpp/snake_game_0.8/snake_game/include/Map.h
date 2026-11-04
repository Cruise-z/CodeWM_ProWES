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

#ifndef INCLUDE_MAP_H_
#define INCLUDE_MAP_H_

#include <vector>
#include <utility>

/// @brief Point structure to represent coordinates
struct Point {
  int x;
  int y;
  
  /// @brief Constructor for Point
  Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/// @brief Game map class that defines boundaries and provides drawing functionality
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  Map(int width, int height);

  /// @brief Draws the game map (placeholder for rendering logic)
  void Draw() const;

  /// @brief Gets the width of the map
  /// @return The width of the map
  int GetWidth() const;

  /// @brief Gets the height of the map
  /// @return The height of the map
  int GetHeight() const;

  /// @brief Checks if a given point is within the map boundaries
  /// @param point The point to check
  /// @return True if point is within bounds, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a given point is occupied by the snake
  /// @param point The point to check
  /// @param snake_segments The segments of the snake to check against
  /// @return True if point is occupied by snake, false otherwise
  bool IsOccupiedBySnake(const Point& point, 
                         const std::vector<Point>& snake_segments) const;

 private:
  /// @brief Width of the game map
  int width_;

  /// @brief Height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_