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

#include "Map.h"
#include <iostream>

/**
 * @brief Construct a new Map object.
 *
 * @param width Width of the map
 * @param height Height of the map
 */
Map::Map(int width, int height) : width_(width), height_(height) {}

/**
 * @brief Draw the current state of the map.
 *
 * This method should be called to render the map with all game elements.
 */
void Map::Draw() const {
    // Create a simple grid representation
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            // Print border or empty space
            if (x == 0 || y == 0 || x == width_ - 1 || y == height_ - 1) {
                std::cout << "#";
            } else {
                std::cout << " ";
            }
        }
        std::cout << "\n";
    }
}

/**
 * @brief Get the width of the map.
 *
 * @return Width of the map
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Get the height of the map.
 *
 * @return Height of the map
 */
int Map::GetHeight() const {
    return height_;
}