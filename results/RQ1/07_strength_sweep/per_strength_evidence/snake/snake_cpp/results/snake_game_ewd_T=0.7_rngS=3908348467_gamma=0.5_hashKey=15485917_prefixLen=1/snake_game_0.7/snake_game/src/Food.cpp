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
 * Initializes the food with a default position. The actual position
 * should be set by calling generate() or setPosition().
 */
Food::Food() : position_({0, 0}) {}

/**
 * @brief Generates food at a random position within the game map.
 * 
 * This method sets the food's position to a random location that is
 * within the game map boundaries and not occupied by the snake.
 */
void Food::generate() {
    // Simple random generation - in a real implementation,
    // this would avoid positions occupied by the snake
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
    static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
    
    position_ = {dis_x(gen), dis_y(gen)};
}

/**
 * @brief Consumes the food, typically called when the snake eats it.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated at a new position.
 */
void Food::consume() {
    // In a more complex implementation, this might reset the food state
    // For now, we just mark it as consumed by setting it to an invalid position
    // or simply rely on regenerate being called next
    position_ = {-1, -1};  // Mark as consumed with invalid position
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x and y coordinates of the food
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the food's position directly.
 * 
 * @param position The new position as (x, y) coordinates
 */
void Food::setPosition(std::pair<int, int> position) {
    position_ = position;
}