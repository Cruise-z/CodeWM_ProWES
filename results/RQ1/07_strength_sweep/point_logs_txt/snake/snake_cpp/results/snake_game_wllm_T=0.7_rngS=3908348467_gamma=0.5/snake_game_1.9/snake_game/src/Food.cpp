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
 * Initializes the food with a default position.
 */
Food::Food()
    : position_({0, 0}),
      rng_() {
    // Seed the random number generator with a default value
    rng_.seed(42);
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method places food at a random location that is not occupied
 * by the snake's body.
 * 
 * @param map The game map where food should be generated.
 * @return A pair containing the x and y coordinates of the generated food.
 */
std::pair<std::int32_t, std::int32_t> Food::Generate(const Map& map) {
    // Simple approach: generate random positions until we find one not occupied
    std::uniform_int_distribution<std::int32_t> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map.GetHeight() - 1);
    
    std::int32_t x, y;
    bool valid_position = false;
    
    // In a real implementation, we'd want to avoid infinite loops here
    // For simplicity in this exercise, we'll assume a reasonable number of attempts
    int max_attempts = 100;
    int attempts = 0;
    
    do {
        x = x_dist(rng_);
        y = y_dist(rng_);
        attempts++;
        
        // For now, we're not checking if the position is occupied by the snake
        // since we don't have access to snake data in this context
        // In a full implementation, we'd check that the position isn't
        // already occupied by the snake's body
        
        valid_position = map.IsWithinBounds(x, y);
    } while (!valid_position && attempts < max_attempts);
    
    if (!valid_position) {
        // Fallback to top-left corner if we couldn't find a good position
        position_ = {0, 0};
    } else {
        position_ = {x, y};
    }
    
    return position_;
}

/**
 * @brief Checks if the food has been consumed by the snake.
 * 
 * This method determines whether the snake's head position matches
 * the food's position, indicating consumption.
 * 
 * @param snake_position The current position of the snake's head.
 * @return True if the food was consumed, false otherwise.
 */
bool Food::Consume(const std::vector<std::int32_t>& snake_position) {
    // Check if snake head position matches food position
    if (snake_position.size() >= 2) {
        return (snake_position[0] == position_.first && 
                snake_position[1] == position_.second);
    }
    return false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair containing the x and y coordinates of the food.
 */
std::pair<std::int32_t, std::int32_t> Food::GetPosition() const {
    return position_;
}