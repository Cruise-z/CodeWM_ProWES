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
 * The Map class defines the playing field for the snake game,
 * including its dimensions and boundary constraints. It provides
 * methods to draw the map and check if positions are within bounds.
 */
class Map {
 public:
  /// @brief Type alias for position coordinates
  using Position = std::pair<int, int>;

  /// @brief Default width of the game map
  static constexpr int kDefaultWidth = 20;
  
  /// @brief Default height of the game map
  static constexpr int kDefaultHeight = 20;

  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Creates a map with standard dimensions (20x20) suitable for
   * a basic snake game implementation.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * Creates a map with specified width and height.
   * 
   * @param width Width of the map in cells
   * @param height Height of the map in cells
   */
  Map(int width, int height);

  /**
   * @brief Draws the current state of the game map.
   * 
   * Renders the map to the display, showing boundaries and any
   * game elements like the snake and food.
   */
  void draw() const;

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * Determines whether a coordinate pair falls within the valid
   * playing area of the map.
   * 
   * @param position The position to check
   * @return true if position is within map boundaries
   * @return false if position is outside map boundaries
   */
  bool is_within_bounds(const Position& position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return int Width in cells
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return int Height in cells
   */
  int get_height() const;

 private:
  /// @brief Width of the game map in cells
  int width_;

  /// @brief Height of the game map in cells
  int height_;
};

#endif  // INCLUDE_MAP_H_