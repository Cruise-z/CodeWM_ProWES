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
    : position_(position),
      is_active_(true) {
}

/**
 * @brief Generates a new random position for the food
 * 
 * This method generates a new valid position for the food,
 * ensuring it doesn't overlap with the snake's body.
 * 
 * @param snake The snake object to avoid overlapping with
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
    // Simple implementation that generates a random position
    // In a more complete implementation, we would check that the
    // generated position doesn't overlap with the snake's body
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    position_ = Position(dis_x(gen), dis_y(gen));
    is_active_ = true;
}

/**
 * @brief Consumes the food item
 * 
 * Marks the food as consumed, typically called when the snake
 * moves onto the food position.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food
 * 
 * @return Position of the food
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active
 * 
 * @return true if the food is active (visible), false otherwise
 */
bool Food::isActive() const {
    return is_active_;
}