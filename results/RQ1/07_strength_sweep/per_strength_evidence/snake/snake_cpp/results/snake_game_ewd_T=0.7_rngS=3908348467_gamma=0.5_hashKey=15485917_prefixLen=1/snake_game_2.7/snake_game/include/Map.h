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

#include <cstdint>

/**
 * @brief Represents the game map and its boundaries.
 * 
 * Manages the dimensions of the game area and provides functionality
 * for drawing the map. The map defines the playable area where the
 * snake and food exist.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with specified dimensions.
     * 
     * @param width Width of the game map in cells
     * @param height Height of the game map in cells
     */
    Map(int16_t width = 20, int16_t height = 20);

    /**
     * @brief Draws the current state of the game map.
     * 
     * This method could be extended to render the map visually,
     * but for now it's a placeholder for future implementation.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map.
     * 
     * @return Width of the map in cells
     */
    int16_t get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return Height of the map in cells
     */
    int16_t get_height() const;

    /**
     * @brief Checks if a given position is within the map boundaries.
     * 
     * @param position Position to check
     * @return true if position is within map boundaries, false otherwise
     */
    bool is_within_bounds(const Position& position) const;

 private:
    // Map dimensions
    int16_t width_;
    int16_t height_;
};

#endif  // INCLUDE_MAP_H_