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
 * @brief Constructs a new Food object.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      consumed_(true) {
}

/**
 * @brief Generates new food at a random position.
 * 
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(std::int32_t map_width, std::int32_t map_height) {
    // Create a random device and generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    // Generate random position
    position_[0] = x_dist(gen);
    position_[1] = y_dist(gen);
    
    // Mark food as not consumed
    consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * This method marks the food as consumed, making it available for regeneration.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food.
 */
const std::vector<std::int32_t>& Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
    return consumed_;
}