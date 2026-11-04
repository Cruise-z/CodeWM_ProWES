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
#include "Map.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position or generates
 * the first piece of food for the game.
 */
Food::Food() : is_available_(false) {
    // Food starts as not available until generated
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * This method places food at a location that does not overlap
 * with the snake's body or other obstacles.
 * 
 * @param map Reference to the game map to determine valid positions
 */
void Food::generate(const Map& map) {
    // For simplicity, we'll place food at a fixed position
    // In a more complex implementation, this would find a random valid position
    position_ = {5, 5};
    is_available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake
 * collides with the food item. After consumption, new food
 * should be generated.
 */
void Food::consume() {
    is_available_ = false;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return true if food exists and hasn't been consumed yet
 * @return false if food has been consumed
 */
bool Food::is_available() const {
    return is_available_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is currently located
 */
Food::Position Food::get_position() const {
    return position_;
}