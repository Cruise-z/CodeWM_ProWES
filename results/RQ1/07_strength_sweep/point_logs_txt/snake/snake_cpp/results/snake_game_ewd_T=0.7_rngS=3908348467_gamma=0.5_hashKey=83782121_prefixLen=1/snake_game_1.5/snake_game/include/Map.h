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
 * The Map class manages the game grid's dimensions and provides
 * functionality for drawing the game state. It defines the playable
 * area and ensures game elements stay within bounds.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Initializes the game map with standard dimensions suitable for
     * a typical snake game.
     */
    Map();

    /**
     * @brief Draws the current game state on the map.
     * 
     * Renders the game elements (snake, food) on the map. This method
     * would typically be responsible for displaying the game visually
     * or updating a graphical representation.
     */
    void draw();

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The number of columns in the game grid.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The number of rows in the game grid.
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The row and column coordinates to check.
     * @return bool True if the position is within the map, false otherwise.
     */
    bool is_within_bounds(const std::pair<int, int>& position) const;

private:
    /** @brief The width of the game map in grid cells */
    static const int kDefaultWidth = 20;
    
    /** @brief The height of the game map in grid cells */
    static const int kDefaultHeight = 20;
    
    /** @brief The width of the game map */
    int width_;
    
    /** @brief The height of the game map */
    int height_;
};

#endif  // INCLUDE_MAP_H_