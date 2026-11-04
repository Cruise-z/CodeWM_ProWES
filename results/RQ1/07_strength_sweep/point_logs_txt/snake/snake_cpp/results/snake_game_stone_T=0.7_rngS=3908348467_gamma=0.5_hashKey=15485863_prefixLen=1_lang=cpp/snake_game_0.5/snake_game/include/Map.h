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
 * @brief Game map class.
 * 
 * This class represents the game map, defining its dimensions and
 * providing methods to interact with the map boundaries.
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
     * @return Width of the map in cells
     */
    std::uint32_t get_width() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return Height of the map in cells
     */
    std::uint32_t get_height() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point Point to check
     * @return True if point is within map boundaries, false otherwise
     */
    bool is_within_bounds(const Point& point) const;

    /**
     * @brief Draws the map (placeholder for future UI implementation).
     * 
     * This method is intended to be overridden or extended for actual
     * rendering purposes in a graphical environment.
     */
    void draw() const;

private:
    /// Width of the map in cells
    std::uint32_t width_;
    
    /// Height of the map in cells
    std::uint32_t height_;
};

#endif  // INCLUDE_MAP_H_