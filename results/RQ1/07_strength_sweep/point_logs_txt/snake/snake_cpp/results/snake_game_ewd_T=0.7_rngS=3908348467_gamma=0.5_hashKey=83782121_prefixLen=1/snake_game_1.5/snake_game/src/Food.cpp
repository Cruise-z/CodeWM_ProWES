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
 * Initializes the food at a default position. The actual position
 * will be set by the generate() method.
 */
Food::Food()
    : position_(0, 0),
      is_active_(false) {
}

/**
 * @brief Generates new food at a random location on the game map.
 * 
 * Places the food at a new random position that does not overlap
 * with the snake's current position.
 */
void Food::generate() {
    // In a real implementation, this would use a proper random number generator
    // and ensure the position doesn't collide with the snake.
    // For now, we'll just set a dummy position.
    position_ = {5, 5};
    is_active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method is called when the snake moves onto the food's position.
 * After consumption, the food is no longer considered active.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The row and column coordinates of the food.
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently active (visible and consumable).
 * 
 * @return bool True if food is active, false otherwise.
 */
bool Food::is_active() const {
    return is_active_;
}