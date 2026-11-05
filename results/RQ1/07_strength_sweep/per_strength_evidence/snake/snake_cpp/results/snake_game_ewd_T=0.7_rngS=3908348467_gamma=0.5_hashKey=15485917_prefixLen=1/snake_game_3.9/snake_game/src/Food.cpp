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
 * @brief Constructs a new Food instance at a specific position
 * @param position Initial position of the food
 */
Food::Food(const Point& position)
    : position_(position), consumed_(false), rng_(std::random_device{}()) {}

/**
 * @brief Constructs a new Food instance at a random position
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake Reference to the snake to avoid placing food on snake
 */
Food::Food(std::int32_t map_width, std::int32_t map_height, const Snake& snake)
    : consumed_(false), rng_(std::random_device{}()) {
    generate(map_width, map_height, snake);
}

/**
 * @brief Generates new food at a random position
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake Reference to the snake to avoid placing food on snake
 */
void Food::generate(std::int32_t map_width, std::int32_t map_height, const Snake& snake) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Generate a random position until we find one that's not occupied by the snake
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    bool position_valid = false;
    while (!position_valid) {
        position_ = Point(x_dist(rng_), y_dist(rng_));
        
        // Check if this position is occupied by the snake
        position_valid = true;
        for (const auto& segment : snake.getSegments()) {
            if (segment.x == position_.x && segment.y == position_.y) {
                position_valid = false;
                break;
            }
        }
    }
    
    consumed_ = false;
}

/**
 * @brief Consumes the food, marking it as eaten
 * 
 * This method is called when the snake head occupies the same position
 * as the food. After consumption, the food should be regenerated.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food
 * @return Current food position
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed
 * @return True if food is consumed, false otherwise
 */
bool Food::isConsumed() const {
    return consumed_;
}