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
 * The Map class manages the game board dimensions and provides methods
 * for drawing the game state. It defines the playable area and ensures
 * game entities stay within bounds.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with default dimensions. The map defines
     * the boundaries within which the snake and food can exist.
     */
    Map();

    /**
     * @brief Draws the current game state on the map.
     * 
     * Renders the map with all game entities (snake and food) positioned
     * according to their current state. This method is responsible for
     * visualizing the game board.
     */
    void draw();

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The number of columns in the game map.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The number of rows in the game map.
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return true if the position is within the map boundaries, false otherwise.
     */
    bool is_within_bounds(int x, int y) const;

private:
    // Width of the game map in cells
    static constexpr int kDefaultWidth = 20;
    
    // Height of the game map in cells
    static constexpr int kDefaultHeight = 20;
    
    // Map dimensions
    int width_;
    int height_;
};

#endif  // INCLUDE_MAP_H_