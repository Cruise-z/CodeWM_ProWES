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
 * @param position The initial position of the food
 */
Food::Food(std::pair<int, int> position) : position_(position) {}

/**
 * @brief Generates a new food item at a random position.
 * 
 * This method updates the food's position to a new random location.
 * The new position is guaranteed to be within the game map boundaries
 * and not overlapping with the snake's body.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake_positions Current positions of the snake's body segments
 */
void Food::generate(int map_width, int map_height, 
                    const std::vector<std::pair<int, int>>& snake_positions) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create uniform distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    bool valid_position = false;
    std::pair<int, int> new_position;
    
    // Keep generating new positions until we find one that's not on the snake
    while (!valid_position) {
        new_position = {x_dist(gen), y_dist(gen)};
        valid_position = true;
        
        // Check if the new position overlaps with any snake segment
        for (const auto& segment : snake_positions) {
            if (segment == new_position) {
                valid_position = false;
                break;
            }
        }
    }
    
    position_ = new_position;
}

/**
 * @brief Checks if the food has been consumed by the snake.
 * 
 * @param snake_head_position Position of the snake's head
 * @return true if the food position matches the snake's head position
 * @return false otherwise
 */
bool Food::consume(const std::pair<int, int>& snake_head_position) const {
    return position_ == snake_head_position;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}