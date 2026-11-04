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
 * Initializes the food at a random position within the game map.
 * 
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
Food::Food(int map_width, int map_height)
    : position_({0, 0}),
      is_consumed_(true),
      rng_(std::random_device{}()),
      map_width_(map_width),
      map_height_(map_height) {
}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a random coordinate within the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param snake_positions Current positions of the snake segments.
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 */
void Food::Generate(const std::vector<std::pair<int, int>>& snake_positions, 
                    int map_width, int map_height) {
    if (snake_positions.empty()) {
        // If no snake positions, just generate at any position
        std::uniform_int_distribution<int> x_dist(0, map_width - 1);
        std::uniform_int_distribution<int> y_dist(0, map_height - 1);
        position_ = {x_dist(rng_), y_dist(rng_)};
        is_consumed_ = false;
        return;
    }

    // Try to find a non-overlapping position
    bool found_position = false;
    int attempts = 0;
    const int max_attempts = 100; // Prevent infinite loop
    
    while (!found_position && attempts < max_attempts) {
        std::uniform_int_distribution<int> x_dist(0, map_width - 1);
        std::uniform_int_distribution<int> y_dist(0, map_height - 1);
        position_ = {x_dist(rng_), y_dist(rng_)};
        
        // Check if this position overlaps with any snake segment
        auto it = std::find(snake_positions.begin(), snake_positions.end(), position_);
        if (it == snake_positions.end()) {
            found_position = true;
        }
        attempts++;
    }
    
    if (!found_position) {
        // If we couldn't find a non-overlapping position, just use any position
        std::uniform_int_distribution<int> x_dist(0, map_width - 1);
        std::uniform_int_distribution<int> y_dist(0, map_height - 1);
        position_ = {x_dist(rng_), y_dist(rng_)};
    }
    
    is_consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated before the next use.
 */
void Food::Consume() {
    is_consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * Returns the coordinate pair representing the position of the food.
 * 
 * @return std::pair<int, int> Position of the food item.
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * Determines whether the current food item is still available for consumption.
 * 
 * @return bool True if food is consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return is_consumed_;
}