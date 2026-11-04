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
 * @brief Game map dimensions and boundary constants.
 */
struct MapDimensions {
    static constexpr uint16_t WIDTH = 20;
    static constexpr uint16_t HEIGHT = 20;
};

/**
 * @brief Game map class.
 * 
 * This class represents the game map, defining its boundaries and
 * providing methods for drawing the game state.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the game map with predefined dimensions.
     */
    Map();

    /**
     * @brief Draws the current game state on the map.
     * 
     * This method renders the snake, food, and map boundaries
     * to visualize the current game state.
     * 
     * @param snake Reference to the snake to render.
     * @param food Reference to the food to render.
     */
    void draw(const Snake& snake, const Food& food) const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position Point to check for boundary inclusion.
     * @return true if the position is within the map, false otherwise.
     */
    bool isInBounds(const Point& position) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return uint16_t representing the map width.
     */
    uint16_t getWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return uint16_t representing the map height.
     */
    uint16_t getHeight() const;

private:
    /// Width of the game map
    uint16_t width_;
    
    /// Height of the game map
    uint16_t height_;
};

#endif  // INCLUDE_MAP_H_