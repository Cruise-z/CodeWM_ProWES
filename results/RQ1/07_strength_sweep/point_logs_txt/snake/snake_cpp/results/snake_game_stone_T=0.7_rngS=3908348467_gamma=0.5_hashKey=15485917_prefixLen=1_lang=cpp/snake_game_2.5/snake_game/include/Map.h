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
#include <cstdint>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map. It ensures that game elements
 * stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with specified dimensions.
   * 
   * @param width The width of the game map.
   * @param height The height of the game map.
   */
  Map(std::int32_t width, std::int32_t height);

  /**
   * @brief Draws the current state of the map.
   * 
   * This method could be used to render the map to a display or log
   * its current state for debugging purposes.
   */
  void draw() const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return std::int32_t The width of the map.
   */
  std::int32_t get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return std::int32_t The height of the map.
   */
  std::int32_t get_height() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check.
   * @return bool True if the position is within bounds, false otherwise.
   */
  bool is_within_bounds(const std::vector<std::int32_t>& position) const;

 private:
  // Width of the game map
  std::int32_t width_;
  
  // Height of the game map
  std::int32_t height_;
};

#endif  // INCLUDE_MAP_H_