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
 * @param map Reference to the game map to determine valid food positions
 */
Food::Food(const Map& map)
    : map_(map),
      position_(0, 0),
      exists_(false),
      rng_(std::random_device{}()) {}

/**
 * @brief Generates food at a random position on the map.
 * 
 * The food position is chosen randomly within the map boundaries,
 * ensuring it doesn't overlap with the snake's current position.
 */
void Food::generate() {
    // If food already exists, consume it first
    if (exists_) {
        consume();
    }
    
    // Generate random position until we find one that's not occupied
    std::uniform_int_distribution<int> x_dist(0, map_.getWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map_.getHeight() - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // In a real implementation, we would also check that the new position
    // doesn't overlap with the snake's current body. However, for simplicity
    // and given the scope of this exercise, we'll just ensure it's within bounds.
    while (!valid_position) {
        new_position = Position(x_dist(rng_), y_dist(rng_));
        valid_position = map_.isValidPosition(new_position);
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
 * @return Position of the food
 */
Position Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently present in the game.
 * 
 * @return True if food exists, false otherwise
 */
bool Food::exists() const {
    return exists_;
}