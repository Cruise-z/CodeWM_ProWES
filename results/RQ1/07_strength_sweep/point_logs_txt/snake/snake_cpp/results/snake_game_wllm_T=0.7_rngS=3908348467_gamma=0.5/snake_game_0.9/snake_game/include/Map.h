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
 * @brief Represents the size of the game map.
 */
struct MapSize {
    uint32_t width;
    uint32_t height;
    
    /**
     * @brief Constructor for MapSize.
     * 
     * @param width Width of the map
     * @param height Height of the map
     */
    MapSize(uint32_t width, uint32_t height) : width(width), height(height) {}
};

/**
 * @brief Game map class.
 * 
 * This class represents the game map, defining its boundaries and providing
 * functionality for checking valid positions within the map.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the game map with specified dimensions.
     * 
     * @param width Width of the map
     * @param height Height of the map
     */
    explicit Map(uint32_t width = 20, uint32_t height = 20);

    /**
     * @brief Gets the size of the game map.
     * 
     * @return MapSize representing the map dimensions
     */
    MapSize GetSize() const;

    /**
     * @brief Checks if a given position is valid within the map boundaries.
     * 
     * A position is considered valid if both x and y coordinates are within
     * the map boundaries (0 to width-1 and 0 to height-1 respectively).
     * 
     * @param position The position to check
     * @return bool True if the position is valid, false otherwise
     */
    bool IsValidPosition(const Point& position) const;

private:
    /** @brief Width of the game map */
    uint32_t width_;
    
    /** @brief Height of the game map */
    uint32_t height_;
};

#endif  // INCLUDE_MAP_H_