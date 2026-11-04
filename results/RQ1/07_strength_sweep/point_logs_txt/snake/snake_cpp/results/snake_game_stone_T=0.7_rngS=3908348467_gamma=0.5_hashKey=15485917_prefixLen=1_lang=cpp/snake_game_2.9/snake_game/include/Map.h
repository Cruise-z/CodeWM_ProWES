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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * This class manages the dimensions of the game map and provides
 * functionality for drawing the map. It ensures that game elements
 * stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height.
   * 
   * @param width The width of the map in cells.
   * @param height The height of the map in cells.
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method would typically render the map to the display,
   * including boundaries and any game elements that are visible
   * on the map.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width of the map in cells.
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height of the map in cells.
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position A pair representing the x and y coordinates to check.
   * @return True if the position is within the map boundaries, false otherwise.
   */
  bool IsWithinBounds(std::pair<int, int> position) const;

 private:
  // Width of the map in cells
  int width_;
  
  // Height of the map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_