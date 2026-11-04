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
Food::Food() : position_({kDefaultX, kDefaultY}), is_active_(true) {}

/**
 * @brief Generates new food at a random location on the map.
 * 
 * Places the food at a new position, typically after it has been consumed
 * or at the start of the game.
 */
void Food::generate() {
    // In a more complete implementation, this would use a proper random number generator
    // For now, we'll just set a fixed position for reproducibility in tests
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
    static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
    
    position_ = {dis_x(gen), dis_y(gen)};
    is_active_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed. This method is typically called when
 * the snake's head occupies the same position as the food.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return bool True if the food is active, false otherwise.
 */
bool Food::is_active() const {
    return is_active_;
}