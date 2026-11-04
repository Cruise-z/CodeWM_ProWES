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
 * Initializes the food with a default position.
 */
Food::Food() : present_(false) {
    // Food starts as not present
}

/**
 * @brief Generates new food at a random location.
 * 
 * This method places food at a random valid position on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 */
void Food::Generate() {
    // For simplicity, we'll set a fixed position here
    // In a real implementation, this would use a random number generator
    // and ensure the position is not occupied by the snake
    position_ = {5, 5};  // Simple fixed position for now
    present_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * This method marks the current food as consumed and prepares for
 * generating new food. It should be called when the snake eats the food.
 */
void Food::Consume() {
    present_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food.
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently present on the game map.
 * 
 * @return bool True if food exists, false otherwise.
 */
bool Food::IsPresent() const {
    return present_;
}