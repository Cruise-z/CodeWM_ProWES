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
#include <cstdint>

/**
 * @brief Map dimensions constants.
 */
constexpr int32_t kMapWidth = 20;
constexpr int32_t kMapHeight = 20;

/**
 * @brief Game map class.
 * 
 * This class represents the game map, handling boundary checks,
 * drawing operations, and map-related utilities.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object.
     * 
     * Initializes the map with default dimensions.
     */
    Map();

    /**
     * @brief Destroy the Map object.
     */
    ~Map() = default;

    /**
     * @brief Check if a position is within the map boundaries.
     * 
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    bool IsValidPosition(const Position& position) const;

    /**
     * @brief Check if a position collides with the map boundaries.
     * 
     * @param position The position to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    bool IsOutOfBounds(const Position& position) const;

    /**
     * @brief Draw the current state of the map.
     * 
     * Renders the map with the snake and food in their current positions.
     * This is a placeholder for actual rendering logic.
     */
    void Draw() const;

    /**
     * @brief Get the width of the map.
     * 
     * @return int32_t The width of the map
     */
    int32_t GetWidth() const;

    /**
     * @brief Get the height of the map.
     * 
     * @return int32_t The height of the map
     */
    int32_t GetHeight() const;

private:
    /// @brief Width of the map
    int32_t width_;
    
    /// @brief Height of the map
    int32_t height_;
};

#endif  // INCLUDE_MAP_H_