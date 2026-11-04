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
 * @brief Represents the game map with boundaries in the Snake game.
 * 
 * This class manages the dimensions of the game area and provides
 * functionality for drawing the map and checking boundary conditions.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the current state of the map.
     * 
     * This method could be used to render the map to a console or graphical display.
     * For now, it serves as a placeholder for future rendering logic.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The width of the map
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The height of the map
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check (x, y)
     * @return true if the position is within bounds, false otherwise
     */
    bool is_within_bounds(const std::pair<int, int>& position) const;

 private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_