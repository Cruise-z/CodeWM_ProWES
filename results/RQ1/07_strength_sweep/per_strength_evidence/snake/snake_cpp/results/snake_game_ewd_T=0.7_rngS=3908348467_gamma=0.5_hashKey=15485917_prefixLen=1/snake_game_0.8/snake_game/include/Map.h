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

#include <iostream>

/**
 * @brief Represents the game map that defines the playing area boundaries.
 * 
 * The Map class handles the game boundaries and provides functionality to
 * draw the game map. It defines the dimensions of the playable area.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with default width and height values.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * @param width Width of the map
   * @param height Height of the map
   */
  Map(int width, int height);

  /**
   * @brief Draws the game map to the console.
   * 
   * This method outputs the current state of the game map to the console,
   * showing the boundaries of the playable area.
   */
  void draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int Width of the map
   */
  int getWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int Height of the map
   */
  int getHeight() const;

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point Point to check
   * @return true if point is within boundaries, false otherwise
   */
  bool isInBounds(const Point& point) const;

 private:
  /// @brief Width of the game map.
  int width_;

  /// @brief Height of the game map.
  int height_;
};

#endif  // INCLUDE_MAP_H_