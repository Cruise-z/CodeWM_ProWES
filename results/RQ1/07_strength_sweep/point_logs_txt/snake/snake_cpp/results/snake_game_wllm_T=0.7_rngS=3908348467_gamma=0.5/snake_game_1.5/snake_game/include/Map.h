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
 * This class encapsulates the map dimensions and provides functionality
 * to check if positions are within the map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object.
     * 
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map.
     * @param height The height of the map.
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Check if a given position is inside the map boundaries.
     * 
     * @param position The position to check.
     * @return true If the position is within the map boundaries.
     * @return false If the position is outside the map boundaries.
     */
    bool IsInside(const std::vector<int>& position) const;

    /**
     * @brief Get the width of the map.
     * 
     * @return int The width of the map.
     */
    int GetWidth() const;

    /**
     * @brief Get the height of the map.
     * 
     * @return int The height of the map.
     */
    int GetHeight() const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif  // INCLUDE_MAP_H_