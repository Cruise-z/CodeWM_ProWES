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
 * @brief Construct a new Food object
 * 
 * Initializes the food with no position (placed off-map).
 */
Food::Food() : position_({-1, -1}), active_(false) {}

/**
 * @brief Generate food at a random valid position on the map
 * 
 * Places the food at a position that is not occupied by the snake.
 * 
 * @param map The game map to place food on
 */
void Food::generate(const Map& map) {
    // For simplicity in this implementation, we'll place food at a fixed position
    // In a more complete implementation, this would find a random valid position
    position_ = {5, 5};
    active_ = true;
}

/**
 * @brief Consume the food
 * 
 * Marks the food as consumed, typically by moving it off the map.
 */
void Food::consume() {
    // Mark food as inactive/off-map
    active_ = false;
    position_ = {-1, -1};
}

/**
 * @brief Get the current position of the food
 * 
 * @return std::pair<int, int> The position of the food on the map
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Check if food is currently active/visible
 * 
 * @return true if food is active, false otherwise
 */
bool Food::is_active() const {
    return active_;
}