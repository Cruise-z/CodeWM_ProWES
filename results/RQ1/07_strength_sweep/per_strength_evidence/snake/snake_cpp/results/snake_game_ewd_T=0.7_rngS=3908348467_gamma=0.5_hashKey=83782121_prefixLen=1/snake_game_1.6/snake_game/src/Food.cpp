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
 * Initializes the food with a default position and marks it as not consumed.
 */
Food::Food() : consumed_(false) {}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a new location within the game map boundaries.
 * This method is typically called when the snake consumes the current food.
 */
void Food::generate() {
    // In a full implementation, this would set a random position
    // For now, we just reset the consumed flag to indicate new food
    consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically triggering the generation of new food.
 * This method is called when the snake moves onto the food's position.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::isConsumed() const {
    return consumed_;
}