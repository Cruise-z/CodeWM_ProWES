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
#include <utility>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * This class handles the game map dimensions and provides functionality
 * for drawing the map. It also defines the valid playing area boundaries.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with default dimensions (width: 20, height: 20).
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width Width of the game map.
     * @param height Height of the game map.
     */
    Map(int width, int height);

    /**
     * @brief Draws the current state of the map.
     * 
     * This method outputs the map representation to the console, showing
     * the snake's body, food position, and empty spaces. It's intended for
     * simple text-based visualization.
     */
    void Draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int Width of the game map.
     */
    int GetWidth() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int Height of the game map.
     */
    int GetHeight() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x X-coordinate to check.
     * @param y Y-coordinate to check.
     * @return bool True if the position is within the map boundaries, false otherwise.
     */
    bool IsValidPosition(int x, int y) const;

private:
    // Map dimensions
    int width_;
    int height_;
};

#endif  // INCLUDE_MAP_H_