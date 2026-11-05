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
 * @brief Represents the game map and its boundaries.
 * 
 * This class encapsulates the game map dimensions and provides
 * methods for drawing the map and checking boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map in cells.
     * @param height The height of the map in cells.
     */
    Map(std::int32_t width = 20, std::int32_t height = 20);

    /**
     * @brief Draws the game map.
     * 
     * This method outputs the current state of the map to the console.
     * It's primarily used for debugging and visualization purposes.
     */
    void Draw() const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map in cells.
     */
    std::int32_t GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map in cells.
     */
    std::int32_t GetHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check.
     * @param y The y-coordinate to check.
     * @return True if the position is within the map boundaries, false otherwise.
     */
    bool IsWithinBounds(std::int32_t x, std::int32_t y) const;

private:
    /** @brief The width of the game map */
    std::int32_t width_;

    /** @brief The height of the game map */
    std::int32_t height_;
};

#endif  // INCLUDE_MAP_H_