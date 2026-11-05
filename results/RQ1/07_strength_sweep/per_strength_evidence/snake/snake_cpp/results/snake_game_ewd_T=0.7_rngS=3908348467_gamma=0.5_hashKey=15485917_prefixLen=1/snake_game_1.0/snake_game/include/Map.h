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
 * @brief Represents a position in the game grid.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Compares two positions for equality.
     */
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

/**
 * @brief Game map class.
 * 
 * This class manages the game grid boundaries and provides utility methods
 * for checking valid positions within the map.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height dimensions.
     * 
     * @param width The width of the game map (default: 20).
     * @param height The height of the game map (default: 20).
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Checks if a position is within the map boundaries.
     * 
     * @param position The position to check.
     * @return true if the position is valid (within boundaries), false otherwise.
     */
    bool is_valid_position(const Position& position) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return The width of the map.
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return The height of the map.
     */
    int get_height() const;

 private:
    // Dimensions of the game map
    int width_;
    int height_;
};

#endif  // INCLUDE_MAP_H_