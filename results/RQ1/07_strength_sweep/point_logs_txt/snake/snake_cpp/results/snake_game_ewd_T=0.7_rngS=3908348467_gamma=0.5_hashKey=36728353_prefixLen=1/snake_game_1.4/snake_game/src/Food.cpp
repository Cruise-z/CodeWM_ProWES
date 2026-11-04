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

#include "Food.h"
#include <random>

Food::Food()
    : position_({-1, -1}),  // Invalid position by default
      available_(false) {
}

void Food::generate(int width, int height) {
    if (width <= 0 || height <= 0) {
        return;
    }
    
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, width - 1);
    std::uniform_int_distribution<> dis_y(0, height - 1);
    
    // Generate random position within map boundaries
    position_ = {dis_x(gen), dis_y(gen)};
    available_ = true;
}

void Food::consume() {
    // Mark food as consumed by setting position to invalid and availability to false
    position_ = {-1, -1};
    available_ = false;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

bool Food::isAvailable() const {
    return available_;
}