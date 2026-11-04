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
#include <iostream>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes food with a default position. The actual position
 * will be set by the generate method.
 */
Food::Food()
    : position_{0, 0},
      consumed_(true),
      rng_(std::random_device{}()) {
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * This method places food at a location that does not collide with
 * the snake's body.
 * 
 * @param map The game map to generate food on
 * @param snake The snake to avoid when placing food
 */
void Food::generate(const Map& map, const Snake& snake) {
    // If food is already generated, mark it as consumed
    if (!consumed_) {
        consumed_ = true;
    }

    // Try to find a valid position for the food
    int max_attempts = 100;  // Prevent infinite loops
    int attempts = 0;
    
    while (attempts < max_attempts) {
        // Generate random position within map bounds
        std::uniform_int_distribution<int> x_dist(0, map.get_width() - 1);
        std::uniform_int_distribution<int> y_dist(0, map.get_height() - 1);
        
        Position new_pos{x_dist(rng_), y_dist(rng_)};
        
        // Check if the position is valid (not occupied by snake)
        bool is_valid = true;
        
        // Check if position is inside map
        if (!map.is_inside(new_pos)) {
            is_valid = false;
        }
        
        // Check if position collides with snake body
        if (is_valid) {
            const auto snake_body = snake.get_body();
            if (std::find(snake_body.begin(), snake_body.end(), new_pos) != snake_body.end()) {
                is_valid = false;
            }
        }
        
        if (is_valid) {
            position_ = new_pos;
            consumed_ = false;
            return;
        }
        
        attempts++;
    }
    
    // If we couldn't find a valid position after max_attempts, 
    // place it at the origin (should rarely happen)
    position_ = Position{0, 0};
    consumed_ = false;
}

/**
 * @brief Consumes the food, marking it as eaten.
 * 
 * This method is called when the snake moves to the food's position.
 * After consumption, the food should be regenerated.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food
 */
Position Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if food has been consumed, false otherwise
 */
bool Food::is_consumed() const {
    return consumed_;
}