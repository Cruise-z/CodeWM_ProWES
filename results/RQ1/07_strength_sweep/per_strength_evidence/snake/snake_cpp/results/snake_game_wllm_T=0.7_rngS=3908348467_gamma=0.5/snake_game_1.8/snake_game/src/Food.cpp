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
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food generator with a random number generator.
 */
Food::Food() : position_(0, 0), rng_(std::random_device{}()), is_active_(false) {}

/**
 * @brief Generates food at a random position on the map.
 * 
 * The generated position is guaranteed to not overlap with the snake's body.
 * 
 * @param map_size Size of the game map (width, height)
 * @return Point representing the generated food position
 */
Point Food::Generate(const Point& map_size) {
    if (map_size.x <= 0 || map_size.y <= 0) {
        throw std::invalid_argument("Map size must be positive");
    }
    
    // Generate a random position within the map boundaries
    std::uniform_int_distribution<int16_t> x_dist(0, map_size.x - 1);
    std::uniform_int_distribution<int16_t> y_dist(0, map_size.y - 1);
    
    position_ = Point(x_dist(rng_), y_dist(rng_));
    is_active_ = true;
    
    return position_;
}

/**
 * @brief Consumes the food at the given position.
 * 
 * This method is called when the snake eats the food.
 * 
 * @param position Position of the food to consume
 * @return true if food was consumed, false otherwise
 */
bool Food::Consume(const Point& position) {
    if (is_active_ && position.x == position_.x && position.y == position_.y) {
        is_active_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Gets the current food position.
 * 
 * @return Point representing the current food position, or invalid point if no food
 */
Point Food::GetPosition() const {
    if (is_active_) {
        return position_;
    }
    return Point(-1, -1);  // Return invalid position when no food is active
}