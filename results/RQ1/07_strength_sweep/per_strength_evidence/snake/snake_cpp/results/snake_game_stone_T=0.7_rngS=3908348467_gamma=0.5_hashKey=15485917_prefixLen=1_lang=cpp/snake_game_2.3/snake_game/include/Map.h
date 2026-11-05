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

#include <cstdint>

/**
 * @brief Represents the game map that defines boundaries and playing field.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map. It ensures that game elements
 * stay within valid boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height dimensions.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    explicit Map(uint32_t width = 20, uint32_t height = 20);

    /**
     * @brief Draws the current state of the game map.
     * 
     * This method could be used to render the map to a display or log
     * its current state for debugging purposes.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return uint32_t The width of the map in cells.
     */
    uint32_t get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return uint32_t The height of the map in cells.
     */
    uint32_t get_height() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point The point to check.
     * @return bool True if the point is inside the map, false otherwise.
     */
    bool is_valid_position(const Point& point) const;

 private:
    /** @brief The width of the game map in cells. */
    uint32_t width_;
    
    /** @brief The height of the game map in cells. */
    uint32_t height_;
};

#endif  // INCLUDE_MAP_H_