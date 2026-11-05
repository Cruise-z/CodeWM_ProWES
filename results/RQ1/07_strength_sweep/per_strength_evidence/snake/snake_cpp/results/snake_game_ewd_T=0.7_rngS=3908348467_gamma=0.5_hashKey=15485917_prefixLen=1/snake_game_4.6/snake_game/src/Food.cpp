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
 * @param position Initial position of the food
 */
Food::Food(const Point& position) 
    : position_(position), 
      valid_(true) {}

/**
 * @brief Constructs a new Food instance at a random position.
 * 
 * @param map The game map to use for generating a valid random position
 * @param snake The snake to ensure food doesn't spawn on top of it
 */
Food::Food(const Map& map, const Snake& snake) {
    generate(map, snake);
}

/**
 * @brief Generates new food at a random valid position.
 * 
 * Ensures the new food position doesn't collide with the snake's body.
 * 
 * @param map The game map to use for generating a valid random position
 * @param snake The snake to ensure food doesn't spawn on top of it
 */
void Food::generate(const Map& map, const Snake& snake) {
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::uint32_t> width_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<std::uint32_t> height_dist(0, map.getHeight() - 1);
    
    Point new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's not on the snake
    while (!valid_position) {
        new_position.x = width_dist(gen);
        new_position.y = height_dist(gen);
        
        // Check if this position is already occupied by the snake
        auto snake_body = snake.getBody();
        auto it = std::find(snake_body.begin(), snake_body.end(), new_position);
        
        // If no match found, this is a valid position
        if (it == snake_body.end()) {
            valid_position = true;
        }
    }
    
    position_ = new_position;
    valid_ = true;
}

/**
 * @brief Consumes the food, returning its position.
 * 
 * This method is typically called when the snake moves onto the food.
 * After consuming, the food position is reset to invalid.
 * 
 * @return Point Position where the food was consumed
 */
Point Food::consume() {
    if (!valid_) {
        throw std::runtime_error("Cannot consume invalid food");
    }
    
    Point consumed_position = position_;
    valid_ = false;
    return consumed_position;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point Position of the food
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently active (valid position).
 * 
 * @return true if food has a valid position, false otherwise
 */
bool Food::isValid() const {
    return valid_;
}