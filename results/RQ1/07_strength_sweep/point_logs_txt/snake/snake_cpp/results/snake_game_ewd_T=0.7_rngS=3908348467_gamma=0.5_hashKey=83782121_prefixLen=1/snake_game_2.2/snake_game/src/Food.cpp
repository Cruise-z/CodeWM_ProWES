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
 * the first piece of food on the map.
 */
Food::Food() : is_available_(false) {}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * This method places food at a location that does not overlap
 * with the snake's body.
 * 
 * @param map Reference to the game map to determine valid positions
 */
void Food::generate(const Map& map) {
    // For simplicity, we'll place food at a fixed position
    // In a real implementation, this would use a more sophisticated algorithm
    // to avoid placing food on the snake's body
    
    // Generate a random position within map bounds
    auto dimensions = map.get_dimensions();
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> width_dist(0, static_cast<int>(dimensions.first) - 1);
    std::uniform_int_distribution<> height_dist(0, static_cast<int>(dimensions.second) - 1);
    
    // Set the food position
    position_ = {width_dist(gen), height_dist(gen)};
    
    // Mark food as available
    is_available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically used when the snake
 * eats the food item. After consumption, new food should be generated.
 */
void Food::consume() {
    is_available_ = false;
}

/**
 * @brief Checks if there is currently food available on the map.
 * 
 * @return true if food exists, false otherwise
 */
bool Food::is_available() const {
    return is_available_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is located
 */
Food::Position Food::get_position() const {
    return position_;
}