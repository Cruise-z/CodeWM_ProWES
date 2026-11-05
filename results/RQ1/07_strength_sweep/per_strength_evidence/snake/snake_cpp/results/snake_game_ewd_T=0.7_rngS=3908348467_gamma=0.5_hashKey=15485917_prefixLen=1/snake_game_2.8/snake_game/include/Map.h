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

#include <utility>

/**
 * @brief Represents the game map boundaries
 * 
 * This class defines the dimensions of the game map and provides
 * functionality for drawing the map boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Default map size is 20x20 cells.
     */
    Map();

    /**
     * @brief Constructs a new Map instance with custom dimensions.
     * 
     * @param width The width of the map in cells
     * @param height The height of the map in cells
     */
    Map(int width, int height);

    /**
     * @brief Draws the game map boundaries.
     * 
     * This method outputs the map representation to the console or other
     * display mechanism. In a real implementation, this might render to
     * a graphical window.
     */
    void draw() const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return int The width of the map in cells
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return int The height of the map in cells
     */
    int getHeight() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return bool True if the point is within the map, false otherwise
     */
    bool isInBounds(const std::pair<int, int>& point) const;

 private:
    /// @brief The width of the game map in cells
    int width_;
    
    /// @brief The height of the game map in cells
    int height_;
};

#endif  // INCLUDE_MAP_H_