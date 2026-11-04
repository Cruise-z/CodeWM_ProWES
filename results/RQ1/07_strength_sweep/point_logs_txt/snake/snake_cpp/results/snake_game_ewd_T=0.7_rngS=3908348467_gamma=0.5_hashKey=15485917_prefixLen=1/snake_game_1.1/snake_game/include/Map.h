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
 * @brief Represents a position in the game grid.
 */
struct Position {
  int x;
  int y;
  
  /**
   * @brief Compares two positions for equality.
   * 
   * @param other The other position to compare with
   * @return true if positions are equal, false otherwise
   */
  bool operator==(const Position& other) const {
    return x == other.x && y == other.y;
  }
};

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the Snake game,
 * including its dimensions and boundary checks.
 */
class Map {
 public:
  /**
   * @brief Constructs a new Map instance with default dimensions.
   * 
   * Initializes the map with a standard 20x20 grid.
   */
  Map();

  /**
   * @brief Constructs a new Map instance with custom dimensions.
   * 
   * @param width The width of the game map
   * @param height The height of the game map
   */
  Map(int width, int height);

  /**
   * @brief Checks if a given position is within the map boundaries.
   * 
   * @param position The position to check
   * @return true if the position is valid, false otherwise
   */
  bool is_valid_position(const Position& position) const;

  /**
   * @brief Gets the width of the game map.
   * 
   * @return The width of the map
   */
  int get_width() const;

  /**
   * @brief Gets the height of the game map.
   * 
   * @return The height of the map
   */
  int get_height() const;

 private:
  /** @brief The width of the game map */
  int width_;
  
  /** @brief The height of the game map */
  int height_;
};

#endif  // INCLUDE_MAP_H_