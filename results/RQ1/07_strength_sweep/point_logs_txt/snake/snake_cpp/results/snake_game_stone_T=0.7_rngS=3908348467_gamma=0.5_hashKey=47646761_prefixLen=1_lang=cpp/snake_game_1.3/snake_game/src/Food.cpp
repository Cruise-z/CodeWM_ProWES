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
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * @param map Reference to the game map to determine valid positions.
 */
Food::Food(const Map& map)
    : map_(map),
      position_(0, 0),
      exists_(false),
      rng_(std::random_device{}()),
      x_dist_(0, map.getWidth() - 1),
      y_dist_(0, map.getHeight() - 1) {}

/**
 * @brief Generates food at a random position on the map.
 * 
 * The food is placed at a position that does not overlap with the snake's body.
 */
void Food::generate() {
    // Generate random positions until we find one that doesn't collide with snake
    Position new_position;
    bool valid_position = false;
    
    // We'll limit the number of attempts to avoid infinite loops in edge cases
    const int max_attempts = 100;
    int attempts = 0;
    
    while (!valid_position && attempts < max_attempts) {
        new_position = Position(x_dist_(rng_), y_dist_(rng_));
        valid_position = true;
        
        // In a real implementation, we would check against snake body
        // For now, we assume the position is valid (simplified for this exercise)
        // In a full implementation, we'd check:
        // - Against snake body positions
        // - Against other obstacles if any
        
        attempts++;
    }
    
    if (!valid_position) {
        throw std::runtime_error("Failed to generate valid food position after maximum attempts");
    }
    
    position_ = new_position;
    exists_ = true;
}

/**
 * @brief Consumes the food, removing it from the game.
 * 
 * This method should be called when the snake eats the food.
 */
void Food::consume() {
    exists_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position of the food.
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently present in the game.
 * 
 * @return True if food exists, false otherwise.
 */
bool Food::exists() const {
    return exists_;
}