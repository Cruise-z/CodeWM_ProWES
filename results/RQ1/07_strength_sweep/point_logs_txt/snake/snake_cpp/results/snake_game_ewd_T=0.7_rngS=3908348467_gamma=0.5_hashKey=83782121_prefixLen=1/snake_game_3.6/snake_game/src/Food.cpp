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
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}),
      available_(false) {
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * Places the food at a location that does not overlap with the snake's body.
 * 
 * @param map Reference to the game map to ensure valid placement.
 * @param snake Reference to the snake to avoid placing food on top of it.
 */
void Food::generate(const Map& map, const Snake& snake) {
    // If food is already available, don't generate again
    if (available_) {
        return;
    }
    
    // Create a random number generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distribution for valid positions
    std::uniform_int_distribution<> x_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<> y_dist(0, map.get_height() - 1);
    
    bool valid_position = false;
    std::vector<int> new_position;
    
    // Keep generating positions until we find one that's valid
    while (!valid_position) {
        new_position = {x_dist(gen), y_dist(gen)};
        
        // Check if this position is within bounds
        if (!map.is_within_bounds(std::make_pair(new_position[0], new_position[1]))) {
            continue;
        }
        
        // Check if this position collides with snake body
        bool collision_with_snake = false;
        for (const auto& segment : snake.get_head_position()) {
            if (segment == new_position[0] && 
                static_cast<int>(snake.get_head_position().size()) > 1 && 
                snake.get_head_position()[1] == new_position[1]) {
                collision_with_snake = true;
                break;
            }
        }
        
        if (!collision_with_snake) {
            valid_position = true;
        }
    }
    
    // Set the food position and mark it as available
    position_ = new_position;
    available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically triggering the snake to grow.
 * After consumption, the food should be regenerated.
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A vector containing the x and y coordinates of the food item.
 */
std::vector<int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently available (not consumed).
 * 
 * @return True if the food exists and hasn't been consumed; false otherwise.
 */
bool Food::is_available() const {
    return available_;
}