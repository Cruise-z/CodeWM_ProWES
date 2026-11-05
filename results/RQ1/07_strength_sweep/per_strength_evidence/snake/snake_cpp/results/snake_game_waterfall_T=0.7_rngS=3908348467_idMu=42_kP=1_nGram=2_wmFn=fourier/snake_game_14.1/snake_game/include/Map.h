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
#include "Food.h"
#include <vector>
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
     * Initializes the map with specified dimensions.
     *
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    Map(int16_t width = 20, int16_t height = 20);

    /**
     * @brief Draws the current game state on the map.
     *
     * Renders the map with snake, food, and borders.
     *
     * @param snake The snake to draw on the map
     * @param food The food to draw on the map
     */
    void Draw(const Snake& snake, const Food& food) const;

    /**
     * @brief Checks if a position is within the map boundaries.
     *
     * @param position The position to check
     * @return True if position is inside the map, false otherwise
     */
    bool IsInside(const Position& position) const;

    /**
     * @brief Gets the width of the map.
     *
     * @return Width in cells
     */
    int16_tGetWidth() const;

    /**
     * @brief Gets the height of the map.
     *
     * @return Height in cells
     */
    int16_t GetHeight() const;

 private:
    int16_t width_;   ///< Map width in cells
    int16_t height_;  ///< Map height in cells
};

#endif  // INCLUDE_MAP_H_