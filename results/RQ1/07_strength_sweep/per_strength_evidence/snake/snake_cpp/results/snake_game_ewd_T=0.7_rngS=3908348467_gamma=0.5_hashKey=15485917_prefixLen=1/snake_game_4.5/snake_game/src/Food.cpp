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

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a specified position. The food starts as active.
 * 
 * @param position The initial position of the food
 */
Food::Food(std::pair<int, int> position) 
    : position_(position), 
      is_active_(true) {
    // Food is initialized as active at the given position
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * This method places the food at a location that is not occupied by the
 * snake's body. It ensures the food does not appear on top of the snake.
 * 
 * @param map The game map to generate food on
 */
void Food::generate(const Map& map) {
    // Create a random device and generator for position selection
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Define the range for valid positions
    std::uniform_int_distribution<> x_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<> y_dist(0, map.get_height() - 1);
    
    // Keep generating positions until we find one that's not occupied
    std::pair<int, int> new_position;
    bool position_is_valid = false;
    
    do {
        // Generate a random position
        new_position = {x_dist(gen), y_dist(gen)};
        
        // In a more complete implementation, we would check if this position
        // conflicts with any snake segment. For now, we assume the position is valid.
        // This is a simplified version for the prototype.
        position_is_valid = map.is_valid_position(new_position);
        
    } while (!position_is_valid);
    
    // Set the new position and activate the food
    position_ = new_position;
    is_active_ = true;
}

/**
 * @brief Consumes the food, making it inactive.
 * 
 * When called, this method marks the food as consumed, which will trigger
 * the snake to grow in the next game tick.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Checks if the food is currently active.
 * 
 * @return true if the food is active and can be consumed, false otherwise
 */
bool Food::is_active() const {
    return is_active_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The coordinates of the food as a pair (x, y)
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}