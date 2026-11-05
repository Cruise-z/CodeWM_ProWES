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

/// @brief Represents a point in the game grid
struct Point {
  int x;
  int y;
  
  /// @brief Default constructor
  Point() : x(0), y(0) {}
  
  /// @brief Constructor with explicit coordinates
  Point(int x, int y) : x(x), y(y) {}
};

/// @brief Game map class representing the boundaries and grid of the game
class Map {
 public:
  /// @brief Constructs a new Map instance with specified dimensions
  /// @param width The width of the map
  /// @param height The height of the map
  Map(int width = 20, int height = 20);
  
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
  /// @return True if the point is within the map, false otherwise
  bool IsWithinBounds(const Point& point) const;
  
  /// @brief Checks if a given point is occupied by the snake
  /// @param point The point to check
  /// @param snake The snake to check against
  /// @return True if the point is occupied by the snake, false otherwise
  bool IsOccupiedBySnake(const Point& point, const class Snake& snake) const;

 private:
  /// @brief The width of the game map
  int width_;
  
  /// @brief The height of the game map
  int height_;
  
  /// @brief The grid representation of the map (for future use)
  std::vector<std::vector<bool>> grid_;
};

#endif  // INCLUDE_MAP_H_