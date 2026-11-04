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
 * This class represents the game map, defining boundaries and providing
 * methods to validate positions within those boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(uint32_t width, uint32_t height);

    /**
     * @brief Gets the width of the map.
     * 
     * @return Width of the map
     */
    uint32_t GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return Height of the map
     */
    uint32_t GetHeight() const;

    /**
     * @brief Checks if a given position is valid (within map boundaries).
     * 
     * @param position Position to check
     * @return True if position is valid, false otherwise
     */
    bool IsValidPosition(const Position& position) const;

private:
    /// @brief Width of the game map
    uint32_t width_;
    
    /// @brief Height of the game map
    uint32_t height_;
};

#endif  // INCLUDE_MAP_H_