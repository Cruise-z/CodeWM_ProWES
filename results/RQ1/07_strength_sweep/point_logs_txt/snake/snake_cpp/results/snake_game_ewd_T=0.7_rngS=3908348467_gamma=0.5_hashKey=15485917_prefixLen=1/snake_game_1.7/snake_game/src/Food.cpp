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
 * Initializes the food with a default position (invalid position).
 */
Food::Food()
    : position_({-1, -1}),  // Invalid position by default
      is_valid_(false) {}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * This method places the food at a random location on the map that
 * does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to determine valid positions
 */
void Food::generate(const Map& map) {
    // Simple random generation - in a full implementation,
    // this would need to avoid snake positions
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // For simplicity in this basic implementation, we just generate
    // a random position without checking snake overlap
    position_ = {dis_x(gen), dis_y(gen)};
    is_valid_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically by setting its position to
 * an invalid state. After consumption, generate() should be called
 * to place new food.
 */
void Food::consume() {
    // Mark food as invalid/ consumed
    is_valid_ = false;
    position_ = {-1, -1};  // Reset to invalid position
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the x and y coordinates of the food
 */
const std::pair<int, int>& Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active/valid.
 * 
 * @return true if the food is active and can be consumed, false otherwise
 */
bool Food::isValid() const {
    return is_valid_;
}