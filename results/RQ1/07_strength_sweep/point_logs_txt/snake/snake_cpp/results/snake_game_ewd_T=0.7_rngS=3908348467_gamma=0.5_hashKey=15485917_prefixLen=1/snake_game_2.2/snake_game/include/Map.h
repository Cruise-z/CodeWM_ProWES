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

#include "Point.h"

/**
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the playing field for the snake game. It manages
 * the map dimensions and provides functionality for drawing the map and
 * checking if positions are within the map boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map in cells
     * @param height The height of the map in cells
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Draws the current state of the map.
     * 
     * This method can be used to visualize the map, including the snake,
     * food, and any other elements. Implementation details depend on the
     * rendering system being used.
     */
    void Draw() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return true if the point is within the map, false otherwise
     */
    bool IsWithinBounds(const Point& point) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map in cells
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map in cells
     */
    int GetHeight() const;

 private:
    /** @brief The width of the map in cells. */
    int width_;
    
    /** @brief The height of the map in cells. */
    int height_;
};

#endif  // INCLUDE_MAP_H_