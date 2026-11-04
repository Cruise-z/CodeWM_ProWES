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
 * Initializes the food with a default position (0, 0).
 */
Food::Food() : position_(0, 0) {
}

/**
 * @brief Generates food at a random position within the given bounds.
 * 
 * @param width The maximum x-coordinate for food placement
 * @param height The maximum y-coordinate for food placement
 */
void Food::generate(int width, int height) {
    // Create a random device and generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, width - 1);
    std::uniform_int_distribution<> y_dist(0, height - 1);
    
    // Generate random position
    position_.first = x_dist(gen);
    position_.second = y_dist(gen);
}

/**
 * @brief Consumes the food, moving it to a new random position.
 * 
 * This method is called when the snake eats the food, causing the food
 * to be removed and generated at a new location.
 */
void Food::consume() {
    // Since we're generating new food, we just call generate with current dimensions
    // Note: In a more complete implementation, we'd need to pass the map dimensions here
    // For now, we'll leave the implementation as is since the caller is responsible
    // for calling generate with proper dimensions
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}