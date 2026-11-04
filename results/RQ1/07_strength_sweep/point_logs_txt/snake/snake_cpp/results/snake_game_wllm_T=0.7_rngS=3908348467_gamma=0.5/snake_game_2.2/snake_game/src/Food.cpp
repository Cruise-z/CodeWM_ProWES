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
 * Initializes the food at a default position. The actual position
 * should be set by calling Generate() method.
 */
Food::Food() : position_({-1, -1}), is_available_(false) {
}

/**
 * @brief Generates food at a random position on the map.
 * 
 * This method places the food at a new random location, avoiding
 * positions occupied by the snake's body.
 * 
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 * @param snake_positions Current positions of the snake's body segments.
 */
void Food::Generate(int map_width, int map_height, 
                   const std::vector<std::pair<int, int>>& snake_positions) {
    if (map_width <= 0 || map_height <= 0) {
        return;
    }
    
    // Create a list of all possible positions
    std::vector<std::pair<int, int>> possible_positions;
    for (int x = 0; x < map_width; ++x) {
        for (int y = 0; y < map_height; ++y) {
            possible_positions.push_back({x, y});
        }
    }
    
    // Remove positions occupied by the snake
    possible_positions.erase(
        std::remove_if(possible_positions.begin(), possible_positions.end(),
            [&snake_positions](const std::pair<int, int>& pos) {
                return std::find(snake_positions.begin(), snake_positions.end(), pos) 
                       != snake_positions.end();
            }),
        possible_positions.end()
    );
    
    // If no valid positions remain, don't place food
    if (possible_positions.empty()) {
        position_ = {-1, -1};
        is_available_ = false;
        return;
    }
    
    // Randomly select a position from the remaining valid positions
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis(0, static_cast<int>(possible_positions.size()) - 1);
    
    position_ = possible_positions[dis(gen)];
    is_available_ = true;
}

/**
 * @brief Consumes the food and marks it as eaten.
 * 
 * This method is called when the snake eats the food. After consumption,
 * the food position becomes invalid until the next Generate() call.
 */
void Food::Consume() {
    is_available_ = false;
    position_ = {-1, -1};
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The (x, y) coordinates of the food,
 *         or (-1, -1) if the food has been consumed.
 */
std::pair<int, int> Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently available.
 * 
 * @return bool True if the food is available (not consumed), false otherwise.
 */
bool Food::IsAvailable() const {
    return is_available_;
}