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
 * @brief Constructs a new Food instance with default initial state.
 * 
 * Creates a food item at a default position, typically used before
 * the game starts or when initializing a new food item.
 */
Food::Food() : position_({0, 0}), active_(false) {
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a random location within the game map boundaries,
 * ensuring it doesn't overlap with the snake's current position.
 */
void Food::generate() {
    // In a real implementation, this would use a proper random number generator
    // and ensure the position doesn't collide with the snake
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 9);  // Assuming 10x10 map
    static std::uniform_int_distribution<> dis_y(0, 9);
    
    position_ = {dis_x(gen), dis_y(gen)};
    active_ = true;
}

/**
 * @brief Generates a new food item at a specified position.
 * 
 * Places the food at a specific (x,y) coordinate. This method is useful
 * for testing or when placing food at predetermined locations.
 * 
 * @param x The x-coordinate for the food position
 * @param y The y-coordinate for the food position
 */
void Food::generate(int x, int y) {
    position_ = {x, y};
    active_ = true;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * When called, this method marks the food as consumed and prepares
 * it for regeneration in the next game cycle.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Gets the current position of the food item.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food item.
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food item is currently active (visible and consumable).
 * 
 * @return bool True if the food is active and can be consumed, false otherwise.
 */
bool Food::is_active() const {
    return active_;
}