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
 * The Map class defines the playable area of the game, including
 * its dimensions and boundaries. It provides methods for drawing
 * the map and checking if positions are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with default dimensions. The map serves
     * as the playing field for the snake and food entities.
     */
    Map();

    /**
     * @brief Draws the game map.
     * 
     * Renders the visual representation of the map. In a terminal-based
     * implementation, this might print the map to stdout with borders
     * and markers for snake and food positions.
     */
    void draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Determines whether a specified coordinate pair falls within
     * the valid playable area of the map.
     * 
     * @param position The x,y coordinates to check.
     * @return true if the position is within bounds, false otherwise.
     */
    bool is_within_bounds(const std::pair<int, int>& position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return int The width of the game map in cells.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return int The height of the game map in cells.
     */
    int get_height() const;

private:
    static constexpr int kDefaultWidth = 20;   ///< Default width of the game map.
    static constexpr int kDefaultHeight = 20;  ///< Default height of the game map.
    
    int width_;   ///< Width of the game map in cells.
    int height_;  ///< Height of the game map in cells.
};

#endif  // INCLUDE_MAP_H_