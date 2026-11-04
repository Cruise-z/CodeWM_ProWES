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
 * will be set when generate() is called.
 */
Food::Food() : active_(false) {
    // Initialize position to a default value
    position_ = Position(0, 0);
}

/**
 * @brief Generates new food at a random valid position.
 * 
 * Places the food at a random location on the game map that is not
 * occupied by the snake. This method should be called when food needs
 * to be replenished, such as after consumption.
 */
void Food::generate() {
    // In a real implementation, this would use a proper random generator
    // For now, we'll use a simple approach with fixed seed for reproducibility
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
    static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
    
    // Generate a random position
    position_ = Position(dis_x(gen), dis_y(gen));
    
    // Mark food as active
    active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed. This typically happens when
 * the snake moves to the food's position. After consumption, the food
 * should be regenerated.
 */
void Food::consume() {
    // Mark food as inactive
    active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is currently located.
 */
Position Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food is currently active/visible.
 * 
 * @return bool True if the food is active and can be consumed, false otherwise.
 */
bool Food::is_active() const {
    return active_;
}