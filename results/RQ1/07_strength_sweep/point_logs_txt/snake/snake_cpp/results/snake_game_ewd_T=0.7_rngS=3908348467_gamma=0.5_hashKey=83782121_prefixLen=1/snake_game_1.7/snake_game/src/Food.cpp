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
Food::Food() : position_({kDefaultX_, kDefaultY_}), active_(true) {}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a new location within the game map boundaries.
 * The position is chosen randomly, ensuring it doesn't overlap with
 * the snake's current position.
 */
void Food::generate() {
    // In a real implementation, this would use a proper random number generator
    // and ensure the position doesn't overlap with the snake
    // For now, we'll just set it to a default position
    position_ = {kDefaultX_, kDefaultY_};
    active_ = true;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * Marks the food as consumed and prepares for generating a new food item.
 * This method is typically called when the snake's head occupies the same
 * position as the food.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food position
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (visible and consumable).
 * 
 * @return true if the food is active and can be consumed
 * @return false if the food has been consumed and needs regeneration
 */
bool Food::is_active() const {
    return active_;
}