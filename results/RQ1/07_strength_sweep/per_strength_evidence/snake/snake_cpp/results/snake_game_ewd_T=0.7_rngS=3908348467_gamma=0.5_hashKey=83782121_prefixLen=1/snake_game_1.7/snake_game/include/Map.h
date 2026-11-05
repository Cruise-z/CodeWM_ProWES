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
 * The Map class defines the playing field for the Snake game, including
 * its dimensions and boundaries. It provides methods for drawing the map
 * and checking if positions are within valid bounds.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Initializes the game map with default width and height values.
     */
    Map();

    /**
     * @brief Draws the current state of the game map.
     * 
     * Renders the game map to the display/output. This could involve
     * printing characters to console, updating a graphical interface,
     * or any other form of visualization.
     */
    void draw();

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Validates whether a specified x,y coordinate pair falls within
     * the valid playing area of the map.
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is within bounds
     * @return false if the position is outside the map boundaries
     */
    bool is_within_bounds(int x, int y) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The width of the map in cells
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The height of the map in cells
     */
    int get_height() const;

private:
    static constexpr int kDefaultWidth_ = 20;   ///< Default width of the game map
    static constexpr int kDefaultHeight_ = 20;  ///< Default height of the game map
    int width_;                                 ///< Current width of the game map
    int height_;                                ///< Current height of the game map
};

#endif  // INCLUDE_MAP_H_