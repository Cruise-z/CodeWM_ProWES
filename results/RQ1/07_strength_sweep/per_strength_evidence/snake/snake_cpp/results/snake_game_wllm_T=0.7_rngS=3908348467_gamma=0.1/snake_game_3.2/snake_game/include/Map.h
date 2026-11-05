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

#include <cstdint>

/**
 * @brief Represents the game map boundaries and drawing functionality.
 * 
 * The map defines the playing area and provides methods for drawing the game state.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width Width of the game map
   * @param height Height of the game map
   */
  Map(int16_t width = 20, int16_t height = 20);

  /**
   * @brief Draws the current game state on the map.
   * 
   * This method should render the map including the snake and food.
   * Implementation details depend on the rendering backend.
   */
  void Draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return Width of the map
   */
  int16_t GetWidth() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return Height of the map
   */
  int16_t GetHeight() const;

  /**
   * @brief Checks if a given point is within the map boundaries.
   * 
   * @param point Point to check
   * @return true if point is inside the map, false otherwise
   */
  bool IsWithinBounds(const Point& point) const;

 private:
  /// Width of the game map
  int16_t width_;
  
  /// Height of the game map
  int16_t height_;
};

#endif  // INCLUDE_MAP_H_