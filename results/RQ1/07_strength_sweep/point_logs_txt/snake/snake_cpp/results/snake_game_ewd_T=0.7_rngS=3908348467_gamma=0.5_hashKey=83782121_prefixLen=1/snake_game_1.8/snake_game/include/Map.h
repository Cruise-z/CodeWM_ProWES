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
 * @brief Represents the game map and defines boundaries for the Snake game.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the game state. It also enforces boundary
 * constraints for the snake and food entities.
 */
class Map {
public:
    /**
     * @brief Constructs a new Map instance with default dimensions.
     * 
     * Creates a game map with default width and height values.
     */
    Map();

    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * Creates a game map with the given width and height.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    Map(int width, int height);

    /**
     * @brief Draws the current game map state.
     * 
     * Renders the game map to the display, including boundaries and any
     * visible game elements like the snake and food.
     */
    void draw();

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int The width of the game map in cells
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int The height of the game map in cells
     */
    int get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return bool True if the position is within the map boundaries, false otherwise
     */
    bool is_within_bounds(int x, int y) const;

    /**
     * @brief Checks if a given position collides with the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return bool True if the position is outside the map boundaries, false otherwise
     */
    bool is_boundary_collision(int x, int y) const;

private:
    /// @brief The width of the game map in cells
    int width_;

    /// @brief The height of the game map in cells
    int height_;
};

#endif  // INCLUDE_MAP_H_