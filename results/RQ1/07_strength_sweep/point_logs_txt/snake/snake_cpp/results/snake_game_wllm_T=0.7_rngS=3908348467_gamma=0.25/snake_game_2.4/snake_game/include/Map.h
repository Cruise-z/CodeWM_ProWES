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

/// @brief Represents the game map/boundary dimensions
struct MapBounds {
  int width;
  int height;
  
  /// @brief Default constructor initializes to 20x20
  MapBounds() : width(20), height(20) {}
  
  /// @brief Constructor with explicit dimensions
  MapBounds(int w, int h) : width(w), height(h) {}
};

/// @brief Game map class managing boundaries and drawing
class Map {
 public:
  /// @brief Constructs a new Map instance with default bounds
  Map();

  /// @brief Constructs a new Map instance with specified bounds
  /// @param bounds The dimensions of the map
  explicit Map(const MapBounds& bounds);

  /// @brief Draws the game map
  void Draw() const;

  /// @brief Gets the map boundaries
  /// @return The map bounds as a MapBounds struct
  MapBounds GetBounds() const;

  /// @brief Checks if a point is within map boundaries
  /// @param point The point to check
  /// @return True if the point is within bounds, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a point is occupied by the snake
  /// @param point The point to check
  /// @param snake The snake to check against
  /// @return True if the point is occupied by the snake, false otherwise
  bool IsOccupiedBySnake(const Point& point, const Snake& snake) const;

 private:
  /// @brief The dimensions of the game map
  MapBounds bounds_;

  /// @brief The game grid represented as a 2D vector
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_