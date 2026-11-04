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
  /// @param bounds The dimensions of the game map
  explicit Map(const MapBounds& bounds);

  /// @brief Draws the game map
  void Draw() const;

  /// @brief Gets the boundaries of the map
  /// @return The map boundaries as a MapBounds struct
  MapBounds GetBounds() const;

  /// @brief Checks if a point is within the map boundaries
  /// @param point The point to check
  /// @return True if the point is within the map, false otherwise
  bool IsWithinBounds(const Point& point) const;

  /// @brief Checks if a point is at the edge of the map
  /// @param point The point to check
  /// @return True if the point is at the edge, false otherwise
  bool IsAtEdge(const Point& point) const;

 private:
  /// @brief The boundaries of the game map
  MapBounds bounds_;
};

#endif  // INCLUDE_MAP_H_