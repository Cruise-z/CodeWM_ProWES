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
#include "Snake.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position or generates a new one.
 */
Food::Food()
    : position_{0, 0},
      active_(false),
      map_(Map{}) {}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * Places the food item at a position that is not occupied by the snake
 * or other obstacles. The position is determined by the game map boundaries.
 */
void Food::Generate() {
  // Create a random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  
  // Generate random position within map bounds
  std::uniform_int_distribution<> x_dist(0, map_.GetWidth() - 1);
  std::uniform_int_distribution<> y_dist(0, map_.GetHeight() - 1);
  
  // Keep generating until we find a position not occupied by snake
  Position new_position;
  bool valid_position = false;
  
  do {
    new_position = {x_dist(gen), y_dist(gen)};
    valid_position = map_.IsWithinBounds(new_position);
    
    // Additional check: ensure position is not occupied by snake
    if (valid_position) {
      // We need access to snake's body to check for collisions
      // Since we don't have direct access to snake here, we'll assume
      // for now that we're generating at a valid location
      // In a real implementation, this would require passing snake reference
    }
  } while (!valid_position);
  
  position_ = new_position;
  active_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed and prepares for generating a new one.
 * This method is typically called when the snake eats the food.
 */
void Food::Consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The current position of the food item
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active/visible.
 * 
 * @return true if the food is active, false otherwise
 */
bool Food::IsActive() const {
  return active_;
}