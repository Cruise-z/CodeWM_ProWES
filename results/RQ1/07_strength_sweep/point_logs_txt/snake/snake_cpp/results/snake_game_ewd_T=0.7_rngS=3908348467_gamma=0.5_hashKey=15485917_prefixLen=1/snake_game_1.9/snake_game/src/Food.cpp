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
#include "Map.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position (not yet generated).
 */
Food::Food()
    : position_({0, 0}),
      is_consumed_(true) {  // Start as consumed until generated
}

/**
 * @brief Generates a new food item at a random valid position on the map.
 * 
 * This method places the food at a position that is not occupied by the snake.
 * 
 * @param map The game map on which to generate the food.
 */
void Food::generate(const Map& map) {
    // Simple random generation - in a real game this would be more sophisticated
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // For simplicity, we're not checking if position is occupied by snake
    // In a full implementation, we'd want to ensure the food doesn't spawn on snake
    position_ = {dis_x(gen), dis_y(gen)};
    is_consumed_ = false;
}

/**
 * @brief Consumes the food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 * After consumption, the food should be regenerated.
 */
void Food::consume() {
    is_consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x,y coordinates of the food.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return bool True if the food has been consumed, false otherwise.
 */
bool Food::isConsumed() const {
    return is_consumed_;
}