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
 * This class represents the game map, defining its boundaries
 * and providing functionality for drawing and collision detection.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(uint16_t width, uint16_t height);

    /**
     * @brief Draws the game map.
     * 
     * This method is responsible for rendering the game map,
     * including boundaries and any other visual elements.
     * In a headless environment, this could be a no-op or
     * provide information for visualization.
     */
    void Draw() const;

    /**
     * @brief Checks if a given point is out of map boundaries.
     * 
     * @param point Point to check for collision
     * @return true if collision (out of bounds), false otherwise
     */
    bool IsCollision(const Point& point) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return Width of the map
     */
    uint16_t GetWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return Height of the map
     */
    uint16_t GetHeight() const;

private:
    // Map dimensions
    uint16_t width_;
    uint16_t height_;
};

#endif  // INCLUDE_MAP_H_