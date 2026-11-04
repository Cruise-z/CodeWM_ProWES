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
 * @brief Game map defining boundaries and rendering
 * 
 * This class represents the game map with fixed dimensions and provides
 * functionality for drawing the map and checking boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    explicit Map(std::uint32_t width, std::uint32_t height);

    /**
     * @brief Draws the current game map.
     * 
     * This method is responsible for rendering the map, including boundaries
     * and any game elements that need visual representation.
     */
    void draw() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point Point to check
     * @return true if point is within map boundaries, false otherwise
     */
    bool isInBounds(const Point& point) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return std::uint32_t Width in cells
     */
    std::uint32_t getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return std::uint32_t Height in cells
     */
    std::uint32_t getHeight() const;

 private:
    /// @brief Width of the map in cells
    std::uint32_t width_;
    
    /// @brief Height of the map in cells
    std::uint32_t height_;
};

#endif  // INCLUDE_MAP_H_