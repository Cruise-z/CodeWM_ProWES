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
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position (0, 0).
 */
Food::Food()
    : position_{0, 0},
      available_(false) {
}

/**
 * @brief Generates a new food item at a random position on the map.
 * 
 * @param width Width of the game map
 * @param height Height of the game map
 * @param snake Reference to the snake to avoid generating food on top of it
 */
void Food::generate(int16_t width, int16_t height, const Snake& snake) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distribution for random positions
    std::uniform_int_distribution<int16_t> x_dist(0, width - 1);
    std::uniform_int_distribution<int16_t> y_dist(0, height - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that's not on the snake
    while (!valid_position) {
        new_position.x = x_dist(gen);
        new_position.y = y_dist(gen);
        
        // Check if this position is occupied by the snake
        valid_position = true;
        for (const auto& segment : snake.get_body()) {
            if (segment == new_position) {
                valid_position = false;
                break;
            }
        }
    }
    
    // Set the new position and mark as available
    position_ = new_position;
    available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After consumption, the next call to
 * generate() will place food at a new location.
 */
void Food::consume() {
    available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position of the food item
 */
Position Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return true if food is available, false otherwise
 */
bool Food::is_available() const {
    return available_;
}