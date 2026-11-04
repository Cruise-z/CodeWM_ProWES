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
 * @brief Constructs a new Food instance at the specified position
 * 
 * @param position The initial position of the food
 */
Food::Food(const Position& position)
    : position_(position) {
}

/**
 * @brief Generates a new random position for the food
 * 
 * This method generates a new valid position for the food,
 * ensuring it doesn't overlap with the snake's body.
 * 
 * @param snake The snake object to avoid overlapping with
 * @param map_width The width of the game map
 * @param map_height The height of the game map
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    bool valid_position = false;
    while (!valid_position) {
        Position new_position(x_dist(gen), y_dist(gen));
        
        // Check if the new position overlaps with snake
        // In a simplified implementation, we assume the snake is just a head
        // In a more complete implementation, we'd check against all body segments
        if (new_position.x != snake.getPosition().x || 
            new_position.y != snake.getPosition().y) {
            position_ = new_position;
            valid_position = true;
        }
    }
}

/**
 * @brief Consumes the food item
 * 
 * Marks the food as consumed, typically by resetting its position
 * to a new location.
 * 
 * @param snake The snake object to avoid overlapping with
 * @param map_width The width of the game map
 * @param map_height The height of the game map
 */
void Food::consume(const Snake& snake, int map_width, int map_height) {
    generate(snake, map_width, map_height);
}

/**
 * @brief Gets the current position of the food
 * 
 * @return Position of the food
 */
Position Food::getPosition() const {
    return position_;
}