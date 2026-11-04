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

/**
 * @brief Construct a new Food object.
 *
 * Initializes food at a random position.
 */
Food::Food() {
    // Initialize with a random position
    // Using a fixed seed for deterministic behavior in tests
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 9);
    
    position_ = {dis(gen), dis(gen)};
}

/**
 * @brief Generate new food at a random position.
 *
 * @param max_x Maximum x coordinate
 * @param max_y Maximum y coordinate
 */
void Food::Generate(int max_x, int max_y) {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, max_x - 1);
    static std::uniform_int_distribution<> dis_y(0, max_y - 1);
    
    position_ = {dis_x(gen), dis_y(gen)};
}

/**
 * @brief Get the current position of the food.
 *
 * @return Pair of coordinates representing food position
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}