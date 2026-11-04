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
 * @brief Game map managing boundaries and drawing.
 *
 * This class encapsulates the game map including:
 * - Size boundaries
 * - Drawing functionality
 * - Boundary checking
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(std::int32_t width, std::int32_t height);

    /**
     * @brief Draws the current game map.
     * 
     * This method is responsible for rendering the map to the display.
     * In a terminal-based implementation, this might print the map
     * with appropriate characters to represent the boundaries.
     */
    void Draw() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return True if position is inside the map, false otherwise
     */
    bool IsInside(const Point& position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return Map width
     */
    std::int32_tGetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return Map height
     */
    std::int32_t GetHeight() const;

 private:
    std::int32_t width_;   ///< Width of the game map
    std::int32_t height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_