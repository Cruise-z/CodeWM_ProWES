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
 * @param map The game map to ensure food doesn't spawn on snake
 */
Food::Food(const Map& map)
    : position_{0, 0}, active_(false), rng_(std::random_device{}()) {
    // Generate initial food position
    generate({}, map);
}

/**
 * @brief Generates new food at a random position not occupied by the snake.
 * 
 * @param snake The snake whose body positions should be avoided
 * @param map The game map to constrain food within bounds
 */
void Food::generate(const Snake& snake, const Map& map) {
    if (!map.isInBounds(position_) || active_) {
        // If current position is invalid or food is already active, 
        // we need to generate a new position
        
        // Create a list of all possible positions
        std::vector<Point> possible_positions;
        for (std::uint32_t x = 0; x < map.getWidth(); ++x) {
            for (std::uint32_t y = 0; y < map.getHeight(); ++y) {
                possible_positions.push_back({static_cast<std::int32_t>(x), 
                                           static_cast<std::int32_t>(y)});
            }
        }
        
        // Remove positions occupied by the snake
        const auto& snake_body = snake.getBody();
        possible_positions.erase(
            std::remove_if(possible_positions.begin(), possible_positions.end(),
                [&snake_body](const Point& p) {
                    return std::find(snake_body.begin(), snake_body.end(), p) 
                        != snake_body.end();
                }),
            possible_positions.end()
        );
        
        // If no valid positions remain, throw an exception
        if (possible_positions.empty()) {
            throw std::runtime_error("No valid position available for food generation");
        }
        
        // Choose a random position from the remaining valid positions
        std::uniform_int_distribution<std::size_t> dist(0, possible_positions.size() - 1);
        position_ = possible_positions[dist(rng_)];
        active_ = true;
    }
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point The current food position
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Consumes the food, marking it as eaten.
 * 
 * This method is typically called when the snake head occupies the same
 * position as the food.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Checks if food is currently active (not consumed).
 * 
 * @return true if food is active, false otherwise
 */
bool Food::isActive() const {
    return active_;
}