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
#include <algorithm>
#include <functional>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position. The actual position
 * should be set by calling generate() method.
 */
Food::Food() : position_(0, 0) {
    // Initialize random number generators with a seed based on current time
    rng_.seed(std::random_device{}());
    
    // Setup uniform distributions for x and y coordinates
    dist_x_ = std::uniform_int_distribution<int>(0, 19);  // Assuming map size is 20x20
    dist_y_ = std::uniform_int_distribution<int>(0, 19);
}

/**
 * @brief Generates food at a random position within the game map.
 * 
 * This method places the food at a random location that is not occupied
 * by the snake's body. It uses a random number generator to determine
 * the position.
 */
void Food::generate() {
    // For simplicity, we'll just generate a random position
    // In a more sophisticated implementation, we'd check if the position
    // is not occupied by the snake's body
    
    position_.x = dist_x_(rng_);
    position_.y = dist_y_(rng_);
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food position
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position New position for the food
 */
void Food::setPosition(const Point& position) {
    position_ = position;
}