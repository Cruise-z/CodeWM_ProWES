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

Map::Map() = default;

bool Map::isWithinBounds(const std::pair<int, int>& position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}

constexpr int Map::getWidth() {
    return width_;
}

constexpr int Map::getHeight() {
    return height_;
}

void Map::draw() const {
    // Draw the map boundaries
    std::cout << "Map boundaries:" << std::endl;
    for (int i = 0; i < height_; ++i) {
        for (int j = 0; j < width_; ++j) {
            // Print border characters
            if (i == 0 || i == height_ - 1 || j == 0 || j == width_ - 1) {
                std::cout << "#";  // Border character
            } else {
                std::cout << " ";  // Empty space inside
            }
        }
        std::cout << std::endl;
    }
}