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
 * @brief Represents the game map with boundaries
 * 
 * This class manages the dimensions of the game map and provides
 * functionality for drawing the map. It ensures that game elements
 * stay within defined boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance with specified dimensions
     * @param width Width of the game map
     * @param height Height of the game map
     */
    explicit Map(std::int32_t width, std::int32_t height);

    /**
     * @brief Draws the game map
     * 
     * This method is responsible for rendering the game map to the display.
     * In a terminal-based implementation, this might print borders and
     * mark positions of game elements.
     */
    void draw() const;

    /**
     * @brief Gets the width of the game map
     * @return Width of the map
     */
    std::int32_t getWidth() const;

    /**
     * @brief Gets the height of the game map
     * @return Height of the map
     */
    std::int32_t getHeight() const;

 private:
    std::int32_t width_;   ///< Width of the game map
    std::int32_t height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_