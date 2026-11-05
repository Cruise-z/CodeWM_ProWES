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

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Validate dimensions
    if (width_ <= 0) {
        width_ = 20;
    }
    if (height_ <= 0) {
        height_ = 20;
    }
}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

void Map::draw() const {
    // Draw top boundary
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
    
    // Draw middle section with empty space
    for (int i = 0; i < height_; ++i) {
        std::cout << "#";  // Left boundary
        for (int j = 0; j < width_; ++j) {
            std::cout << " ";  // Empty space
        }
        std::cout << "#\n";  // Right boundary
    }
    
    // Draw bottom boundary
    for (int i = 0; i < width_ + 2; ++i) {
        std::cout << "#";
    }
    std::cout << "\n";
}

bool Map::isWithinBounds(std::pair<int, int> position) const {
    return (position.first >= 0 && position.first < width_ &&
            position.second >= 0 && position.second < height_);
}