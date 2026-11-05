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
 * Initializes the food with a random position on the map.
 * 
 * @param map Reference to the game map to determine valid positions.
 */
Food::Food(const Map& map)
    : rng_(rd_()) {
    generate(map);
}

/**
 * @brief Generates new food at a random valid position.
 * 
 * This method places the food at a location that is not occupied
 * by the snake's body.
 * 
 * @param snake Reference to the snake to avoid placing food on it.
 * @param map Reference to the game map to ensure valid positioning.
 */
void Food::generate(const Snake& snake, const Map& map) {
    // Create a list of all possible positions on the map
    std::vector<Point> possible_positions;
    for (uint16_t x = 0; x < map.getWidth(); ++x) {
        for (uint16_t y = 0; y < map.getHeight(); ++y) {
            possible_positions.emplace_back(x, y);
        }
    }
    
    // Remove positions occupied by the snake
    const auto snake_body = snake.getBody();
    possible_positions.erase(
        std::remove_if(possible_positions.begin(), possible_positions.end(),
            [&snake_body](const Point& pos) {
                return std::find(snake_body.begin(), snake_body.end(), pos) 
                    != snake_body.end();
            }),
        possible_positions.end()
    );
    
    // If no valid positions remain, throw an exception
    if (possible_positions.empty()) {
        throw std::runtime_error("No valid positions available for food generation");
    }
    
    // Select a random position from the remaining valid positions
    std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
    position_ = possible_positions[dist(rng_)];
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method determines if the snake's head is currently at the same
 * position as the food.
 * 
 * @param snake Reference to the snake to check against food position.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Food::consume(const Snake& snake) {
    return snake.getPosition() == position_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food's position.
 */
Point Food::getPosition() const {
    return position_;
}