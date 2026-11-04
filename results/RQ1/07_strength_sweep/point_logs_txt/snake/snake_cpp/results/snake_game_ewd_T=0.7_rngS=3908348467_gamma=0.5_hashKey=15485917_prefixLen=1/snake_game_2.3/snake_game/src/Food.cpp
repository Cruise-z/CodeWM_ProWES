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
        is_available_ = false;
        return;
    }

    std::uniform_int_distribution<int> x_dist(0, map_width - 1);
    std::uniform_int_distribution<int> y_dist(0, map_height - 1);
    
    Point new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that doesn't collide with snake
    while (!valid_position) {
        new_position = {x_dist(rng_), y_dist(rng_)};
        
        // Check if this position overlaps with any snake segment
        auto it = std::find_if(snake_body.begin(), snake_body.end(),
                              [&new_position](const Point& segment) {
                                  return segment == new_position;
                              });
        
        // If no overlap found, this is a valid position
        valid_position = (it == snake_body.end());
    }
    
    position_ = new_position;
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