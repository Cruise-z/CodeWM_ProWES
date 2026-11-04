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
 * @brief Represents the game map and boundaries.
 * 
 * The Map class defines the playing area for the Snake game, including
 * its dimensions and boundaries. It provides functionality for drawing
 * the map and managing its size.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Creates a game map with default width and height. The default
     * dimensions are 20x20 grid cells.
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Creates a game map with the given width and height in grid cells.
     * 
     * @param width Width of the map in grid cells
     * @param height Height of the map in grid cells
     */
    Map(int width, int height);

    /**
     * @brief Draws the game map.
     * 
     * Renders the visual representation of the game map. This could
     * involve printing to console, updating a graphical display, or
     * other visualization methods depending on the implementation.
     */
    void draw();

    /**
     * @brief Gets the width of the map.
     * 
     * Returns the number of grid cells along the width of the map.
     * 
     * @return int The width of the map
     */
    int get_width() const;

    /**
     * @brief Gets the height of the map.
     * 
     * Returns the number of grid cells along the height of the map.
     * 
     * @return int The height of the map
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Determines whether the specified coordinates are valid positions
     * within the current map dimensions.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the position is within bounds, false otherwise
     */
    bool is_within_bounds(int x, int y) const;

private:
    /// @brief The width of the game map in grid cells
    int width_;

    /// @brief The height of the game map in grid cells
    int height_;
};

#endif  // INCLUDE_MAP_H_