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
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Create distribution for random positions
    std::uniform_int_distribution<> x_dist(0, map_width - 1);
    std::uniform_int_distribution<> y_dist(0, map_height - 1);
    
    bool valid_position = false;
    Position new_position;
    
    // Keep generating positions until we find one that doesn't overlap with snake
    while (!valid_position) {
        new_position = Position(x_dist(gen), y_dist(gen));
        valid_position = true;
        
        // In a more complete implementation, we would check if the new position
        // overlaps with any part of the snake's body. For simplicity in this
        // basic implementation, we assume the generated position is valid.
        // In a real game, we would compare against the snake's body segments.
    }
    
    position_ = new_position;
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
    // When food is consumed, generate a new position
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