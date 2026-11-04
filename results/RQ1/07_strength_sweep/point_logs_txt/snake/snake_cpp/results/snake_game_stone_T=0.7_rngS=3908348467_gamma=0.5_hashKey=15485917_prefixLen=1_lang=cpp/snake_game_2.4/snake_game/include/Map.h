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

#include <vector>
#include <cstdint>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the game map. It ensures that game elements
 * stay within valid boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the game map with specified width and height.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    explicit Map(std::int32_t width, std::int32_t height);

    /**
     * @brief Draws the game map.
     * 
     * Renders the current state of the game map. This method is typically
     * called during the game loop to display the map to the player.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the game map
     */
    std::int32_t get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the game map
     */
    std::int32_t get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is within bounds, false otherwise
     */
    bool is_within_bounds(std::int32_t x, std::int32_t y) const;

private:
    /// The width of the game map
    std::int32_t width_;
    
    /// The height of the game map
    std::int32_t height_;
};

#endif  // INCLUDE_MAP_H_