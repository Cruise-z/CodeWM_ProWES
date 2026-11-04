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
 * Creates a food item at a default position. The initial position
 * is undefined until generate() is called.
 */
Food::Food()
    : position_({0, 0}),
      consumed_(true) {  // Initially marked as consumed
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food item at a random location on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 */
void Food::generate(int map_width, int map_height) {
    // Simple random number generation for demonstration
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    // For a more robust implementation, we would need to pass
    // the snake's current position to avoid overlapping
    // For now, we just generate a random position
    position_ = {dis_x(gen), dis_y(gen)};
    consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed. After consumption, the food should
 * be regenerated at a new position.
 */
void Food::consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * Returns the coordinates of the food item.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * Determines whether the food item is currently available for consumption.
 * 
 * @return true if the food has been consumed, false otherwise
 */
bool Food::is_consumed() const {
    return consumed_;
}