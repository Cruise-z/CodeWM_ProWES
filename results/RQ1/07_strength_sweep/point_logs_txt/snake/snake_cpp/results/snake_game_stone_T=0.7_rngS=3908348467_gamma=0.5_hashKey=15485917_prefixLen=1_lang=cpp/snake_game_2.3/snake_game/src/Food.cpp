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
 * Initializes food at a random position on the map.
 * 
 * @param map_size The dimensions of the game map.
 */
Food::Food(const Point& map_size)
    : position_{0, 0},
      available_(false),
      rng_(std::random_device{}()) {
    // Generate initial food position
    generate(Snake(Point{0, 0}), map_size);
}

/**
 * @brief Generates new food at a random valid position.
 * 
 * Ensures that the new food position does not overlap with
 * any snake body segments.
 * 
 * @param snake The current snake object to avoid overlapping with.
 * @param map_size The dimensions of the game map.
 */
void Food::generate(const Snake& snake, const Point& map_size) {
    if (map_size.x <= 0 || map_size.y <= 0) {
        throw std::invalid_argument("Map size must be positive");
    }

    // Get snake body positions for collision checking
    const auto& snake_body = snake.get_body();
    
    // Keep trying until we find a valid position
    while (true) {
        // Generate random position within map bounds
        std::uniform_int_distribution<int32_t> x_dist(0, map_size.x - 1);
        std::uniform_int_distribution<int32_t> y_dist(0, map_size.y - 1);
        
        Point new_position{x_dist(rng_), y_dist(rng_)};
        
        // Check if this position overlaps with snake body
        bool overlaps = std::any_of(
            snake_body.begin(), 
            snake_body.end(),
            [&new_position](const Point& segment) {
                return segment == new_position;
            }
        );
        
        // If no overlap, set this as our food position
        if (!overlaps) {
            position_ = new_position;
            available_ = true;
            return;
        }
    }
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed and prepares for generating new food.
 * This method is typically called when the snake head occupies
 * the same position as the food.
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point The coordinates of the food item.
 */
Point Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return bool True if food exists, false otherwise.
 */
bool Food::is_available() const {
    return available_;
}