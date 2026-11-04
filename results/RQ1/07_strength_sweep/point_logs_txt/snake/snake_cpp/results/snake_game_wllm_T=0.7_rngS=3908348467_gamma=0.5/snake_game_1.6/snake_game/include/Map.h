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

#include <vector>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * This class encapsulates the map's dimensions and provides functionality
 * to check if positions are within the map boundaries. It serves as the
 * spatial container for the game elements like snake and food.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the map in grid units.
     * @param height The height of the map in grid units.
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position A vector containing x and y coordinates to check.
     * @return true if the position is inside the map, false otherwise.
     */
    bool IsInside(const std::vector<int>& position) const;

    /**
     * @brief Gets the width of the map.
     * 
     * @return The width of the map in grid units.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return The height of the map in grid units.
     */
    int GetHeight() const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif  // INCLUDE_MAP_H_