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
 * @brief Represents the game map in the Snake game.
 * 
 * This class manages the dimensions of the game area and provides
 * functionality for drawing the map. It defines the boundaries of the
 * game world and ensures that game elements stay within these limits.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height dimensions.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the game map.
     * 
     * This method is responsible for rendering the game map to the display.
     * In a console-based implementation, this might print the map to stdout.
     * In a graphical implementation, this would handle rendering logic.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map in cells
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map in cells
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return true if the position is inside the map, false otherwise
     */
    bool is_valid_position(std::pair<int, int> position) const;

 private:
    /// @brief The width of the game map in cells
    int width_;
    
    /// @brief The height of the game map in cells
    int height_;
};

#endif  // INCLUDE_MAP_H_