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

#include "Snake.h"
#include <cstdint>

/**
 * @brief Game map class.
 *
 * Represents the game board and manages boundaries and drawing operations.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     *
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    Map(int16_t width = 20, int16_t height = 20);

    /**
     * @brief Gets the width of the map.
     *
     * @return Width of the map in cells
     */
    int16_tGetWidth() const;

    /**
     * @brief Gets the height of the map.
     *
     * @return Height of the map in cells
     */
    int16_t GetHeight() const;

    /**
     * @brief Checks if a position is within the map boundaries.
     *
     * @param position The position to check
     * @return True if the position is inside the map, false otherwise
     */
    bool IsInside(const Position& position) const;

    /**
     * @brief Draws the current state of the map.
     *
     * This method is responsible for rendering the map with its contents.
     * In a real implementation, this might interact with a display system.
     */
    void Draw() const;

 private:
    int16_t width_;   ///< Width of the map in cells
    int16_t height_;  ///< Height of the map in cells
};

#endif  // INCLUDE_MAP_H_