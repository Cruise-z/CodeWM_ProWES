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
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      active_(false) {
    // Food starts inactive and will be generated on first call to generate()
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * This method places the food at a new location, typically after it has been consumed.
 */
void Food::generate() {
    // Generate a random position within reasonable bounds
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(1, 18);  // Avoid edges
    static std::uniform_int_distribution<> dis_y(1, 18);  // Avoid edges
    
    position_ = {dis_x(gen), dis_y(gen)};
    active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as eaten, which will trigger regeneration of new food.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active/visible.
 * 
 * @return bool True if the food is active, false otherwise
 */
bool Food::is_active() const {
    return active_;
}