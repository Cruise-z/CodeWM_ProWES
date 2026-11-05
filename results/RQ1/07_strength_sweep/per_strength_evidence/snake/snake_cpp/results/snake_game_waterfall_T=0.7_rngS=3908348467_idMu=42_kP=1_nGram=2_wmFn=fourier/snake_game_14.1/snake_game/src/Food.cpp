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
 * Initializes the food at a random position on the map.
 *
 * @param map The game map used to determine valid food positions
 */
Food::Food(const Map& map)
    : rng_(std::random_device{}()) {
    Generate(Snake(), map);  // Generate initial food position
}

/**
 * @brief Generates new food at a random valid position.
 *
 * Places food at a position that doesn't collide with the snake's body.
 *
 * @param snake The snake whose body positions must be avoided
 * @param map The game map used to determine valid positions
 */
void Food::Generate(const Snake& snake, const Map& map) {
    std::uniform_int_distribution<int16_t> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<int16_t> y_dist(0, map.GetHeight() - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // Keep generating positions until we find one that doesn't collide with snake
    while (!valid_position) {
        new_position = Position(x_dist(rng_), y_dist(rng_));
        
        // Check if the new position collides with any snake segment
        valid_position = true;
        for (const Position& segment : snake.GetBodyPositions()) {
            if (segment.x == new_position.x && segment.y == new_position.y) {
                valid_position = false;
                break;
            }
        }
        
        // Also ensure the position is within map bounds
        if (valid_position && !map.IsInside(new_position)) {
            valid_position = false;
        }
    }
    
    position_ = new_position;
}

/**
 * @brief Gets the current position of the food.
 *
 * @return The food position as a Position object
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Consumes the food by moving it to a new position.
 *
 * This method should be called when the snake eats the food.
 * It will generate a new food position.
 *
 * @param snake The snake that ate the food
 * @param map The game map used to determine valid positions
 */
void Food::Consume(const Snake& snake, const Map& map) {
    Generate(snake, map);
}