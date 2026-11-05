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
 * Initializes the food with a random position on the game map.
 * 
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
Food::Food(int map_width, int map_height)
    : is_available_(true),
      rng_(std::random_device{}()) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    generate({}, map_width, map_height);
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * Ensures the new food position does not overlap with the snake's body.
 * 
 * @param snake_body The current snake body positions to avoid.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const std::vector<std::pair<int, int>>& snake_body,
                    int map_width,
                    int map_height) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Create a uniform distribution for x and y coordinates
    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    bool valid_position = false;
    int attempts = 0;
    const int max_attempts = 1000; // Prevent infinite loops
    
    while (!valid_position && attempts < max_attempts) {
        // Generate a random position
        position_ = {x_dist(rng_), y_dist(rng_)};
        
        // Check if this position overlaps with any snake segment
        auto it = std::find_if(snake_body.begin(), snake_body.end(),
                              [this](const std::pair<int, int>& segment) {
                                  return segment == position_;
                              });
        
        // If no overlap found, this is a valid position
        if (it == snake_body.end()) {
            valid_position = true;
        }
        
        attempts++;
    }
    
    // If we couldn't find a valid position after max_attempts, 
    // we'll just place it at a random position (might overlap)
    if (!valid_position && !snake_body.empty()) {
        position_ = {x_dist(rng_), y_dist(rng_)};
    }
    
    is_available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed and prepares for generating new food.
 */
void Food::consume() {
    is_available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food item.
 */
const std::pair<int, int>& Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return True if food exists, false otherwise.
 */
bool Food::is_available() const {
    return is_available_;
}