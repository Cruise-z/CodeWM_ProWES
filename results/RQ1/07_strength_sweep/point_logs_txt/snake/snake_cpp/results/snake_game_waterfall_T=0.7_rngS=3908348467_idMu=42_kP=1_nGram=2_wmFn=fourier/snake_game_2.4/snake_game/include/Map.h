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
 * @brief Map class represents the game map and its boundaries.
 *
 * This class manages the dimensions of the game map and provides
 * methods for drawing the map.
 */
class Map {
 public:
  /**
   * @brief Construct a new Map object.
   *
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Get the width of the map.
   *
   * @return int The width of the map.
   */
  int GetWidth() const;

  /**
   * @brief Get the height of the map.
   *
   * @return int The height of the map.
   */
  int GetHeight() const;

  /**
   * @brief Draw the game map.
   *
   * This method could be used to render the map visually.
   * For now, it's a placeholder for potential visualization logic.
   */
  void Draw() const;

 private:
  /// The width of the game map
  static constexpr int kDefaultWidth = 20;
  
  /// The height of the game map
  static constexpr int kDefaultHeight = 20;
  
  /// The width of the map
  int width_;
  
  /// The height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_