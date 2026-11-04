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
 * @brief Represents the game map that defines boundaries and drawing area.
 * 
 * The Map class manages the game boundaries and provides methods to
 * draw the game state. It defines the playable area and ensures game
 * elements stay within valid bounds.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Creates a map with default width and height. The default dimensions
     * are suitable for a standard game setup.
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Creates a map with the given width and height. These dimensions
     * define the playable area of the game.
     * 
     * @param width The width of the game map in grid cells
     * @param height The height of the game map in grid cells
     */
    Map(int width, int height);

    /**
     * @brief Draws the current game state on the map.
     * 
     * Renders the game elements (snake, food) on the map. This method
     * would typically be called during the game loop to display the
     * current state to the player.
     */
    void draw();

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The width of the game map in grid cells.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The height of the game map in grid cells.
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    bool is_within_bounds(int x, int y) const;

private:
    /// @brief The width of the game map in grid cells
    int width_;

    /// @brief The height of the game map in grid cells
    int height_;

    /// @brief Default width of the game map
    static constexpr int kDefaultWidth = 20;

    /// @brief Default height of the game map
    static constexpr int kDefaultHeight = 20;
};

#endif // INCLUDE_MAP_H_