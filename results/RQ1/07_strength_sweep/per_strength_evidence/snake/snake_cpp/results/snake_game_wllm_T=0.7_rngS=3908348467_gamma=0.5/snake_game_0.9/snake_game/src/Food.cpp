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

// Static member definition
std::mt19937 Food::rng_(std::random_device{}());

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a specified position.
 * 
 * @param position The initial position of the food
 */
Food::Food(const Point& position)
    : position_(position), available_(true) {
}

/**
 * @brief Generates new food at a random position.
 * 
 * Creates food at a random location within the game map boundaries,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param map The game map to generate food within
 * @param snake The snake to avoid overlapping with
 */
void Food::Generate(const Map& map, const Snake& snake) {
    if (available_) {
        // If food is already available, we don't generate new food
        return;
    }

    // Get map dimensions
    MapSize map_size = map.GetSize();
    
    // Generate random position until we find a valid one
    Point new_position;
    bool valid_position = false;
    
    while (!valid_position) {
        // Generate random coordinates within map boundaries
        std::uniform_int_distribution<int32_t> x_dist(0, static_cast<int32_t>(map_size.width) - 1);
        std::uniform_int_distribution<int32_t> y_dist(0, static_cast<int32_t>(map_size.height) - 1);
        
        new_position = Point(x_dist(rng_), y_dist(rng_));
        
        // Check if position is valid and not occupied by snake
        if (map.IsValidPosition(new_position)) {
            // Check if position doesn't overlap with snake
            bool overlapping = false;
            for (const auto& segment : snake.GetBody()) {
                if (segment.x == new_position.x && segment.y == new_position.y) {
                    overlapping = true;
                    break;
                }
            }
            
            if (!overlapping) {
                valid_position = true;
            }
        }
    }
    
    // Set new position and make food available
    position_ = new_position;
    available_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed and returns whether the operation was successful.
 * Once consumed, the food cannot be consumed again.
 * 
 * @return bool True if food was successfully consumed, false otherwise
 */
bool Food::Consume() {
    if (available_) {
        available_ = false;
        return true;
    }
    return false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food position
 */
Point Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently available.
 * 
 * @return bool True if the food hasn't been consumed yet, false otherwise
 */
bool Food::IsAvailable() const {
    return available_;
}

/**
 * @brief Gets the body of the snake (for collision checking).
 * 
 * @return const std::vector<Point>& Reference to the snake's body segments
 */
const std::vector<Point>& Snake::GetBody() const {
    return body_;
}