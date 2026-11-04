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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the game area, including its dimensions and
 * provides methods for drawing the map. It ensures that game entities
 * stay within valid boundaries.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with default width and height of 20 units.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the map in units
   * @param height The height of the map in units
   */
  Map(int width, int height);

  /**
   * @brief Draws the game map.
   * 
   * This method outputs the current state of the map to the console.
   * In a more complex implementation, this could render graphics or
   * update a display buffer.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the map in units
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the map in units
   */
  int GetHeight() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param x The x-coordinate to check
   * @param y The y-coordinate to check
   * @return bool True if the position is within the map, false otherwise
   */
  bool IsWithinBounds(int x, int y) const;

 private:
  /// Width of the game map in units
  int width_;
  
  /// Height of the game map in units
  int height_;
};

#endif  // INCLUDE_MAP_H_