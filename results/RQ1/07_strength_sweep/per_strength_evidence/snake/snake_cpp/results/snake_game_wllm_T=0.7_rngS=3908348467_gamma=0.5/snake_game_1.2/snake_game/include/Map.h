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
 * This class represents the game map, defining the boundaries and
 * providing functionality for checking valid positions within the map.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width Width of the map in cells
     * @param height Height of the map in cells
     */
    Map(uint16_t width = 20, uint16_t height = 20);

    /**
     * @brief Gets the width of the map.
     * 
     * @return Width of the map
     */
    uint16_t GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return Height of the map
     */
    uint16_t GetHeight() const;

    /**
     * @brief Checks if a given position is valid (within map boundaries).
     * 
     * @param position Position to check
     * @return True if position is within map boundaries, false otherwise
     */
    bool IsValidPosition(const Position& position) const;

private:
    /// @brief Width of the game map
    uint16_t width_;
    
    /// @brief Height of the game map
    uint16_t height_;
};

#endif  // INCLUDE_MAP_H_