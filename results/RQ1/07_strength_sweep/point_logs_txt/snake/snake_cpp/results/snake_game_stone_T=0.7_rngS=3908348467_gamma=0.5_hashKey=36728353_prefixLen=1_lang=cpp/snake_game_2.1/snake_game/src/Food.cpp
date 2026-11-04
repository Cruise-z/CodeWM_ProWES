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
    : position_{0, 0},
      consumed_(true) {  // Start as consumed so it gets generated on first run
}

void Food::generate() {
    // Generate a random position within reasonable bounds
    // Using a simple random number generator for demonstration
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.first = dis_x(gen);
    position_.second = dis_y(gen);
    
    consumed_ = false;  // Mark as available for consumption
}

void Food::consume() {
    consumed_ = true;
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

void Food::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

bool Food::isConsumed() const {
    return consumed_;
}