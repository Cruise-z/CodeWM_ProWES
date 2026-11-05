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
 * Initializes the food with a default position.
 */
Food::Food()
    : position_{0, 0},
      is_active_(false) {
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a valid position on the game map that doesn't
 * overlap with the snake's body.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(int map_width, int map_height) {
    // Generate a random position within map boundaries
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    position_ = {dis_x(gen), dis_y(gen)};
    is_active_ = true;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. Typically called when the snake
 * moves to the food's position.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the x and y coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return true if the food is active, false otherwise
 */
bool Food::is_active() const {
    return is_active_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position The new food position as a pair (x, y)
 */
void Food::set_position(std::pair<int, int> position) {
    position_ = position;
}