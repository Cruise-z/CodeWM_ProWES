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
#include <functional>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position on the map.
 */
Food::Food() : position_(0, 0), rng_(std::random_device{}()) {}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * Ensures the new food position does not overlap with the snake's body.
 * 
 * @param snake The snake object to avoid overlapping with
 * @param map The game map to generate food on
 */
void Food::Generate(const Snake& snake, const Map& map) {
    // Create a lambda to check if a point is occupied by the snake
    auto is_snake_position = [&snake](const Point& pos) -> bool {
        return pos.x == snake.GetPosition().x && pos.y == snake.GetPosition().y;
    };
    
    // Generate a random position until we find one that doesn't overlap with snake
    std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
    
    Point new_position;
    do {
        new_position = Point(x_dist(rng_), y_dist(rng_));
    } while (is_snake_position(new_position) || 
             !map.IsWithinBounds(new_position));
    
    position_ = new_position;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food's position
 */
Point Food::GetPosition() const {
    return position_;
}

/**
 * @brief Sets the food's position.
 * 
 * @param position The new position for the food
 */
void Food::SetPosition(const Point& position) {
    position_ = position;
}