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
 * @brief Represents the game map/boundary
 * 
 * Manages the dimensions of the game area and provides methods for
 * checking if positions are within bounds.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    Map(std::uint32_t width, std::uint32_t height);

    /**
     * @brief Gets the width of the map.
     * 
     * @return std::uint32_t Width of the map
     */
    std::uint32_t getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return std::uint32_t Height of the map
     */
    std::uint32_t getHeight() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point Point to check
     * @return true if point is within map boundaries, false otherwise
     */
    bool isInBounds(const Point& point) const;

    /**
     * @brief Draws the map (placeholder for rendering logic)
     * 
     * This method is currently a placeholder and can be extended to
     * implement actual drawing functionality if needed.
     */
    void draw() const;

 private:
    std::uint32_t width_;   ///< Width of the map in cells
    std::uint32_t height_;  ///< Height of the map in cells
};

#endif  // INCLUDE_MAP_H_