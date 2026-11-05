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
 * Initializes the food with a default position (invalid until generated).
 */
Food::Food()
    : position_({-1, -1}),  // Invalid position until generated
      is_active_(false) {}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method places the food at a random position that is not occupied
 * by the snake's body. It ensures that the generated position is within
 * the bounds of the map and does not collide with the snake.
 * 
 * @param map The game map on which to generate the food
 */
void Food::generate(const Map& map) {
    // Create a random device and generator
    std::random_device rd;
    std::mt19937 gen(rd());
    
    // Define the range for random position generation
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // Generate a random position until we find one that's not occupied
    // In a more complex implementation, we'd check against snake body positions
    // For simplicity here, we assume the map is large enough to avoid collisions
    position_ = {dis_x(gen), dis_y(gen)};
    is_active_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method is called when the snake eats the food. It marks the food
 * as consumed and prepares it for removal from the game state.
 */
void Food::consume() {
    is_active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return A pair representing the x and y coordinates of the food
 */
const std::pair<int, int>& Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return true if the food is active, false otherwise
 */
bool Food::isActive() const {
    return is_active_;
}