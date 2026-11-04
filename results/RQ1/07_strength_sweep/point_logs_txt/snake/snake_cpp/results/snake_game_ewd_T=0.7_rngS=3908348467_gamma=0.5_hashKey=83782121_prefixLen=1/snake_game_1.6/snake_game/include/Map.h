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

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playable area of the game, including its dimensions
 * and boundaries. It provides functionality for drawing the map and checking
 * if positions are within the valid game area.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Initializes the map with standard width and height values.
     */
    Map();

    /**
     * @brief Draws the game map.
     * 
     * Renders the visual representation of the game map, including boundaries
     * and any decorative elements. This method is typically called during each
     * frame of the game loop.
     */
    void draw();

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * Determines whether a specified coordinate falls within the valid playing
     * area of the map.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return bool True if the position is within bounds, false otherwise
     */
    bool isInBounds(int x, int y) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return int The width of the game map in cells
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return int The height of the game map in cells
     */
    int getHeight() const;

private:
    static constexpr int kDefaultWidth = 20;   ///< Default width of the map
    static constexpr int kDefaultHeight = 20;  ///< Default height of the map
    
    int width_;   ///< The current width of the map
    int height_;  ///< The current height of the map
};

#endif  // INCLUDE_MAP_H_