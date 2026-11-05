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
#include <iostream>

/**
 * @brief Game map class.
 * 
 * This class represents the game map, handling its dimensions,
 * boundaries, and rendering.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map.
     * @param height The height of the map.
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the current state of the game map.
     * 
     * Renders the map including the snake and food positions.
     * 
     * @param snake The snake to render on the map.
     * @param food The food to render on the map.
     */
    void Draw(const Snake& snake, const Food& food) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map.
     */
    int GetHeight() const;

    /**
     * @brief Checks if a point is within the map boundaries.
     * 
     * @param point The point to check.
     * @return true if the point is within the map boundaries, false otherwise.
     */
    bool IsInBounds(const Point& point) const;

    /**
     * @brief Checks if a point collides with the snake's body.
     * 
     * @param point The point to check.
     * @param snake The snake to check against.
     * @return true if the point collides with the snake's body, false otherwise.
     */
    bool IsCollision(const Point& point, const Snake& snake) const;

private:
    // Map dimensions
    int width_;
    int height_;
    
    // Map representation (used for drawing)
    mutable std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_