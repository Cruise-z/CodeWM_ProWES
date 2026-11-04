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
 * The Map class defines the playing field for the snake game, including
 * its dimensions and boundaries. It provides methods to check if positions
 * are within the map boundaries and to render the map.
 */
class Map {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Map instance.
   * 
   * Initializes the map with default dimensions.
   */
  Map();

  /**
   * @brief Draws the game map.
   * 
   * This method renders the game map to the screen or output stream.
   * In a headless environment, this might be a no-op or log the map state.
   */
  void Draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param pos The position to check
   * @return bool True if the position is within the map, false otherwise
   */
  bool IsValidPosition(const Position& pos) const;

  /**
   * @brief Gets the width of the map.
   * 
   * @return int The width of the game map
   */
  int GetWidth() const;

  /**
   * @brief Gets the height of the map.
   * 
   * @return int The height of the game map
   */
  int GetHeight() const;

 private:
  /// @brief The width of the game map
  static const int kDefaultWidth;
  
  /// @brief The height of the game map
  static const int kDefaultHeight;
  
  /// @brief The width of the game map
  int width_;
  
  /// @brief The height of the game map
  int height_;
};

#endif  // INCLUDE_MAP_H_