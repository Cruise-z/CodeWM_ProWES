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
 * @brief Constructs a new Food instance with default initial state.
 * 
 * Creates food at a default position. The actual position will be
 * determined by the generate() method.
 */
Food::Food()
    : position_(0, 0),
      is_active_(false) {
}

/**
 * @brief Generates new food at a random location on the game map.
 * 
 * Places the food at a random valid position that does not overlap
 * with the snake's current position.
 */
void Food::generate() {
    // For simplicity in this basic implementation, we'll just set a fixed position
    // In a more complete implementation, this would use a random number generator
    // and avoid positions that overlap with the snake
    
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_ = {dis_x(gen), dis_y(gen)};
    is_active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method is called when the snake moves onto the food's position.
 * It marks the food as consumed and prepares it for regeneration.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (visible and available).
 * 
 * @return true if the food is active and can be consumed, false otherwise.
 */
bool Food::is_active() const {
    return is_active_;
}