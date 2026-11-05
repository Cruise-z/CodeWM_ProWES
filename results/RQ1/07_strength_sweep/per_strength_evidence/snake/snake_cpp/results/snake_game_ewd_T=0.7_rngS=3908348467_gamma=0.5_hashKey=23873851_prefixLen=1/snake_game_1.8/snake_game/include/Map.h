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
 * @brief Represents the game map and its boundaries
 * 
 * This class handles the dimensions of the game map
 * and provides information about map boundaries.
 */
class Map {
public:
    /**
     * @brief Construct a new Map object with default size
     * 
     * Creates a map with default dimensions of 20x20 cells.
     */
    Map();

    /**
     * @brief Construct a new Map object with specified dimensions
     * 
     * Creates a map with the specified width and height in cells.
     * 
     * @param width The width of the map in cells
     * @param height The height of the map in cells
     */
    Map(int width, int height);

    /**
     * @brief Get the dimensions of the map
     * 
     * @return std::pair<int, int> The width and height of the map
     */
    std::pair<int, int> get_size() const;

    /**
     * @brief Check if a position is within the map boundaries
     * 
     * @param position The position to check
     * @return true if the position is within the map boundaries
     * @return false if the position is outside the map boundaries
     */
    bool is_within_bounds(const std::pair<int, int>& position) const;

    /**
     * @brief Check if a position is valid (within map boundaries and not occupied)
     * 
     * @param position The position to check
     * @return true if the position is valid
     * @return false if the position is invalid
     */
    bool is_valid_position(const std::pair<int, int>& position) const;

private:
    // Width of the map in cells
    int width_;
    
    // Height of the map in cells
    int height_;
};

#endif  // INCLUDE_MAP_H_