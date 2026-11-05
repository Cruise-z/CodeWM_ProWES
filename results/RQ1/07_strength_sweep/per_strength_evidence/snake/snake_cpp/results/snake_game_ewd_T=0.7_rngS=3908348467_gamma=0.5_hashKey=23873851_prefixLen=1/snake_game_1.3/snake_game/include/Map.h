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

#include <utility>
#include <vector>

/**
 * @brief Represents a point on the game grid.
 */
using Point = std::pair<int, int>;

/**
 * @brief Map class represents the game playing area.
 * 
 * This class handles the game map boundaries and rendering.
 * It provides information about the map dimensions and ensures
 * that game elements stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object with specified dimensions.
   * 
   * Initializes the game map with given width and height.
   * 
   * @param width The width of the game map in grid cells.
   * @param height The height of the game map in grid cells.
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Destroy the Map object.
   */
  ~Map() = default;

  /**
   * @brief Draw the current state of the game map.
   * 
   * This method renders the game map, including boundaries and any game elements.
   * In a terminal-based implementation, this might print ASCII characters.
   */
  void draw() const;

  /**
   * @brief Get the width of the game map.
   * 
   * @return int The width of the map in grid cells.
   */
  int get_width() const;

  /**
   * @brief Get the height of the game map.
   * 
   * @return int The height of the map in grid cells.
   */
  int get_height() const;

  /**
   * @brief Check if a given point is within the map boundaries.
   * 
   * @param point The point to check.
   * @return true if the point is within the map boundaries, false otherwise.
   */
  bool is_within_bounds(const Point& point) const;

  /**
   * @brief Check if a given point is at a boundary edge.
   * 
   * @param point The point to check.
   * @return true if the point is on the edge of the map, false otherwise.
   */
  bool is_on_edge(const Point& point) const;

 private:
  // Width of the game map in grid cells
  int width_;
  
  // Height of the game map in grid cells
  int height_;
};

#endif  // INCLUDE_MAP_H_