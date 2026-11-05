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

// Forward declaration
struct Point;

/**
 * @brief Game map class
 * 
 * Manages the game map boundaries and provides drawing functionality.
 * Handles map dimensions and ensures game entities stay within valid bounds.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object
   * 
   * @param width Width of the map in cells
   * @param height Height of the map in cells
   */
  explicit Map(uint32_t width = 20, uint32_t height = 20);

  /**
   * @brief Get the width of the map
   * 
   * @return uint32_t representing the map width
   */
  uint32_t GetWidth() const;

  /**
   * @brief Get the height of the map
   * 
   * @return uint32_t representing the map height
   */
  uint32_t GetHeight() const;

  /**
   * @brief Check if a point is within map boundaries
   * 
   * @param point Point to check
   * @return true if point is within map boundaries, false otherwise
   */
  bool IsValidPoint(const Point& point) const;

  /**
   * @brief Draw the current game state
   * 
   * This method would typically render the game elements to a display.
   * In a headless environment, this might log information or prepare
   * data for further processing.
   */
  void Draw() const;

 private:
  // Map dimensions
  uint32_t width_;
  uint32_t height_;
};

#endif  // INCLUDE_MAP_H_