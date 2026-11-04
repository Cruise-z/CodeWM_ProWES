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

/**
 * @brief Represents the game map boundaries and provides map-related functionality
 * 
 * The Map class defines the game arena dimensions and provides methods for
 * drawing the map and checking boundary conditions. It serves as the container
 * for the game world.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with standard width and height values.
   */
  Map();

  /**
   * @brief Draws the current state of the game map.
   * 
   * This method renders the map to the display/output. In a terminal-based
   * implementation, this might print characters representing the map elements.
   */
  void draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int representing the map width in cells
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int representing the map height in cells
   */
  int getHeight() const;

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point The point to check
   * @return true if the point is inside the map, false otherwise
   */
  bool isInBounds(const Point& point) const;

 private:
  /// @brief The width of the game map in cells
  static constexpr int kDefaultWidth = 20;
  
  /// @brief The height of the game map in cells
  static constexpr int kDefaultHeight = 20;
  
  /// @brief The width of the map
  int width_;
  
  /// @brief The height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_