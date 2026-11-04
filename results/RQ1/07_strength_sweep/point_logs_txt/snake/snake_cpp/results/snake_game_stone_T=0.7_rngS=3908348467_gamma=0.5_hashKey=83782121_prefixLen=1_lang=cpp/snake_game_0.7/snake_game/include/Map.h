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
 * @brief Represents the game map and its boundaries.
 * 
 * The Map class defines the game area, including its dimensions and boundaries.
 * It provides methods to draw the map and check if positions are within the
 * valid game area.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with default dimensions (width = 20, height = 20).
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Draws the game map.
     * 
     * This method renders the game map to the screen or output device.
     * It should be called each frame to update the visual representation
     * of the game area.
     */
    void Draw();

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position The (x, y) coordinates to check.
     * @return bool True if the position is valid, false otherwise.
     */
    bool IsValidPosition(const std::pair<int, int>& position) const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The width of the map.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The height of the map.
     */
    int GetHeight() const;

private:
    // Width of the game map
    int width_;
    
    // Height of the game map
    int height_;
};

#endif  // INCLUDE_MAP_H_