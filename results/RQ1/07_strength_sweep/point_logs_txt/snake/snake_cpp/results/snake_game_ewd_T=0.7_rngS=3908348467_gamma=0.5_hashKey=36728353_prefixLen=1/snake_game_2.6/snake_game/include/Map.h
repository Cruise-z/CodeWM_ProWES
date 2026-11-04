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
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map.
 */
class Map {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with specified width and height dimensions.
   * 
   * @param width The width of the map in cells
   * @param height The height of the map in cells
   */
  Map(int width = 20, int height = 20);

  /**
   * @brief Gets the width of the map.
   * 
   * @return The width in cells
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return The height in cells
   */
  int getHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param pos The position to check
   * @return True if position is valid, false otherwise
   */
  bool isValidPosition(const Position& pos) const;

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map to console or other output.
   * In a headless environment, this might be a no-op or log the map state.
   */
  void draw() const;

 private:
  /// Width of the map in cells
  int width_;
  
  /// Height of the map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_