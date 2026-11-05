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

// Static constant definitions
const Point Food::kInvalidPosition_ = {-1, -1};

/**
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a default position and generates the first food item.
 */
Food::Food() : position_(kInvalidPosition_), is_available_(false), rng_(std::random_device{}()) {}

/**
 * @brief Generate a new food item at a random valid position.
 * 
 * This method places food at a location that does not overlap with
 * the snake's current body positions.
 * 
 * @param snake The snake instance to avoid placing food on its body.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
    if (map_width <= 0 || map_height <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }
    
    // Get all current snake positions
    auto snake_positions = snake.get_body_positions();
    
    // Generate a random position until we find one not occupied by the snake
    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    Point new_position;
    bool valid_position = false;
    
    do {
        new_position = {x_dist(rng_), y_dist(rng_)};
        
        // Check if this position overlaps with any snake segment
        valid_position = std::find(snake_positions.begin(), snake_positions.end(), new_position) 
                        == snake_positions.end();
    } while (!valid_position);
    
    position_ = new_position;
    is_available_ = true;
}

/**
 * @brief Consume the current food item.
 * 
 * Marks the current food as eaten and prepares for generating new food.
 * This method is typically called when the snake head occupies the same
 * position as the food.
 */
void Food::consume() {
    is_available_ = false;
    position_ = kInvalidPosition_;
}

/**
 * @brief Get the current position of the food.
 * 
 * @return Point The coordinates of the current food item.
 */
Point Food::get_position() const {
    return position_;
}

/**
 * @brief Check if there is currently food on the map.
 * 
 * @return true if food exists, false otherwise.
 */
bool Food::is_available() const {
    return is_available_;
}